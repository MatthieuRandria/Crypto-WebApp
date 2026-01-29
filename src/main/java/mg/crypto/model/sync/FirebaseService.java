package mg.crypto.model.sync;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.api.core.ApiFuture;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import com.google.firebase.database.DatabaseReference;
import com.google.gson.Gson;
//import mg.crypto.nofication.Token;
import mg.crypto.model.crypto.EvolutionCrypto;
import mg.crypto.model.fonds.Fonds;
import mg.crypto.model.portefeuille.Portefeuille;
import mg.crypto.model.profil.CryptoFavoris;
import mg.crypto.model.profil.User;
import mg.crypto.model.transaction.Transaction;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class FirebaseService {
    Firestore database;
    Gson gson;
    Connection connectionDB;
    DatabaseReference reference;

    public FirebaseService() {
    }

    public Firestore getDatabase() {
        return database;
    }

    public void setDatabase(Firestore database) {
        this.database = database;
    }

    public Gson getGson() {
        return gson;
    }

    public void setGson(Gson gson) {
        this.gson = gson;
    }

    public Connection getConnectionDB() {
        return connectionDB;
    }

    public void setConnectionDB(Connection connectionDB) {
        this.connectionDB = connectionDB;
    }

    public DatabaseReference getReference() {
        return reference;
    }

    public void setReference(DatabaseReference reference) {
        this.reference = reference;
    }

    public static boolean isInternetAvailable() {
        try {
            URL url = new URL("https://www.google.com");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("HEAD");
            connection.setConnectTimeout(3000);
            connection.setReadTimeout(3000);
            int responseCode = connection.getResponseCode();
            return  (200 <= responseCode && responseCode <= 299);
        }catch (IOException e) {
            return false;
        }
    }

    public static Firestore initializeFirestore() throws IOException {
        if (isInternetAvailable()) {
            FileInputStream serviceAccount = new FileInputStream("firebase.json");

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            if (FirebaseApp.getApps().isEmpty()){
                FirebaseApp.initializeApp(options);
            }
            return FirestoreClient.getFirestore();
        }
        return null;
    }

    public void processPendingTasks() throws Exception {
        if (!isInternetAvailable()) {
            return;
        }
        // FIREBASE TO JAVA
        System.out.println("Verification des donnes dans Firebase");
        ApiFuture<QuerySnapshot> query = this.getDatabase().collection("operation").get();
        QuerySnapshot querySnapshot = query.get();
        System.out.println("Avy @ FB: "+querySnapshot.getDocuments().size());
        for (DocumentSnapshot document : querySnapshot.getDocuments()) {
            Operation task = document.toObject(Operation.class);
            if (task!=null){
                if (!task.getIsprocessed()){
                    System.out.println("Getting :"+task.getTable_type());
                    if (this.executeOperationForJava(task)){
                        task.setProcessed(true);
                        DocumentReference ref = this.getDatabase().collection("operation").document(String.valueOf(task.getId_operation()));
                        ref.set(task);
//                        ref.delete().get();
                    }
                }
            }
        }

        // supprime Evolutions dans Firebase
        // insert

        // JAVA TO FIREBASE
        Operation [] pendingTasks = new Operation().findAllByisProcessed(false,this.getConnectionDB());
        System.out.println("Alefa any @FB: "+pendingTasks.length);
        for (Operation op : pendingTasks) {
            System.out.println("action:" +op.getAction());
            if (this.executeOperationForFirebase(op)){
                System.out.println("finished");
                op.setProcessed(true);
                System.out.println("deleting...");
                op.del(this.getConnectionDB());
                System.out.println("deleted");
            }else System.out.println("failed");
        }
    }

//  Donnees Firebase vers java
    public boolean executeOperationForJava(Operation op) throws SQLException, JsonProcessingException, ExecutionException, InterruptedException {
        System.out.println(op.getAction());
        System.out.println("sync depuis firebase");
        if (op.getAction().equalsIgnoreCase("CREATE")){
            System.out.println("Creation de :"+op.getData());
            Object obj = createObj(op.getTable_type(),op.getData());
            DocumentReference ref = this.getDatabase().collection(op.getTable_type()).document(String.valueOf(op.getTable_id()));
            this.executeQueryForObject(ref,obj,op.getAction());
            System.out.println("Created " + obj.toString());
            return true;
        }
        if (op.getAction().equalsIgnoreCase("UPDATE")){
            System.out.println("Updating in firebase");
            System.out.println(op.getData());
            Object obj = createObj(op.getTable_type(),op.getData());
            DocumentReference ref = this.getDatabase().collection(op.getTable_type()).document(String.valueOf(op.getTable_id()));
            this.executeQueryForObject(ref,obj,op.getAction());
            System.out.println("Updated " + obj.toString());
            return true;
        }
        if (op.getAction().equalsIgnoreCase("DELETE")){
            System.out.println("Deleting in firebase");
            System.out.println(op.getData());
            Object obj = createObj(op.getTable_type(),op.getData());
            DocumentReference ref = this.getDatabase().collection(op.getTable_type()).document(String.valueOf(op.getTable_id()));
            ref.delete().get();
            this.executeQueryForObject(ref,obj,op.getAction());
            System.out.println("Deleted " + obj.toString());
            return true;
        }
        return false;
    }

//   Donnees Java vers firebase
    public boolean executeOperationForFirebase(Operation op) throws SQLException, JsonProcessingException, ExecutionException, InterruptedException {
        if (op.getAction().equalsIgnoreCase("CREATE")){
            System.out.println("sync vers firebase");
            Object obj = createObj(op.getTable_type(),op.getData());
            DocumentReference ref = this.getDatabase().collection(op.getTable_type()).document(String.valueOf(op.getTable_id()));
            System.out.println(new Gson().toJson(obj));
            try {
                System.out.println(op.getTable_type());
                System.out.println(op.getTable_id());
                System.out.println(op.getIsprocessed());
                ApiFuture<WriteResult> future=ref.set(obj);
                WriteResult result = future.get(); // Bloque jusqu'à ce que Firestore réponde
                System.out.println("Document écrit à : " + result.getUpdateTime());
            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Erreur lors de l'écriture : " + e.getMessage());
            }
            System.out.println("Created " + obj.toString());
            return true;
        }
        if (op.getAction().equalsIgnoreCase("UPDATE")){
            Object obj = createObj(op.getTable_type(),op.getData());
            DocumentReference ref = this.getDatabase().collection(op.getTable_type()).document(String.valueOf(op.getTable_id()));
            ref.set(obj);
            System.out.println("Updated " + obj.toString());
            return true;
        }
        if (op.getAction().equalsIgnoreCase("DELETE")){
            System.out.println("Deleting in firebase");
            Object obj = createObj(op.getTable_type(),op.getData());
            DocumentReference ref = this.getDatabase().collection(op.getTable_type()).document(String.valueOf(op.getTable_id()));
            ref.delete().get();
            System.out.println("Deleted " + obj.toString());
            return true;
        }
        return false;
    }

    public Object createObj (String name,String data) throws JsonProcessingException {
        if (name.equalsIgnoreCase("fonds")){
            return this.getGson().fromJson(data, Fonds.class);
        }
        if (name.equalsIgnoreCase("transaction")){
            return this.getGson().fromJson(data, Transaction.class);
        }
        if (name.equalsIgnoreCase("portefeuille")){
            return this.getGson().fromJson(data, Portefeuille.class);
        }
        if (name.equalsIgnoreCase("evolution_crypto")){
            return this.getGson().fromJson(data, EvolutionCrypto.class);
        }
        if (name.equalsIgnoreCase("users")){
            return this.getGson().fromJson(data, User.class);
        }
        if (name.equalsIgnoreCase("favoris")){
            return this.getGson().fromJson(data, CryptoFavoris.class);
        }
        return null;
    }

    public void executeQueryForObject(DocumentReference document,Object obj,String action) throws JsonProcessingException, SQLException, ExecutionException, InterruptedException {
        if (obj.getClass() == User.class){
            User item = (User) obj;
            if (action.equalsIgnoreCase("update")){
                item.update("sary","id_user",this.getConnectionDB());
            }
        }

        if (obj.getClass() == CryptoFavoris.class){
            CryptoFavoris item = (CryptoFavoris) obj;
            if (action.equalsIgnoreCase("create")){
                try {
                    item.insertFavoris(this.getConnectionDB());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                String itemid = String.valueOf(item.getLastInsertedId(connectionDB));
                document.delete().get();
                DocumentReference ref = this.getDatabase().collection("favoris").document(itemid);
                ref.set(item);
            }
            if (action.equalsIgnoreCase("update")){
                item.update("","id_favoris",this.getConnectionDB());
            }
            if (action.equalsIgnoreCase("delete")){
                item.delete("id_favoris",this.getConnectionDB());
            }
        }

        if (obj.getClass() == Fonds.class){
            Fonds item = (Fonds) obj;
            if (action.equalsIgnoreCase("create")){
                try {
                    item.create(this.getConnectionDB());
                    System.out.println("Fonds inserted");
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                String itemid = String.valueOf(item.getLastInsertedId(connectionDB));

                document.delete().get();
                System.out.println("Fonds deleted");
                DocumentReference ref = this.getDatabase().collection("fonds").document(itemid);
                ref.set(item);
            }
            if (action.equalsIgnoreCase("update")){
                item.update("status","id_fonds",this.getConnectionDB());
            }
            if (action.equalsIgnoreCase("delete")){
                item.delete("id_user,id_crypto",this.getConnectionDB());
            }
        }

//        if (obj.getClass() == Token.class){
//            Token item = (Token) obj;
//            if (action.equalsIgnoreCase("create")){
//                item.insert(this.getConnectionDB());
//                item = item.findLast(this.getConnectionDB());
//                document.delete().get();
//                DocumentReference ref = this.getDatabase().collection("token").document(String.valueOf(item.getId()));
//                ref.set(item);
//            }
//            if (action.equalsIgnoreCase("delete")){
//                item.delete("id",this.getConnectionDB());
//            }
//        }
    }

    public void deleteFirstNDocuments( String collectionName,String champ, int limit) throws ExecutionException, InterruptedException {
        CollectionReference collectionRef = this.database.collection(collectionName);

        // 1️⃣ Récupérer les 10 premiers documents
        ApiFuture<QuerySnapshot> future = collectionRef.orderBy(champ, Query.Direction.ASCENDING).limit(limit).get();
        List<QueryDocumentSnapshot> documents = future.get().getDocuments();

        // 2️⃣ Supprimer chaque document un par un
        for (QueryDocumentSnapshot document : documents) {
            System.out.println("Suppression du document : " + document.getId());
            document.getReference().delete();
        }
        System.out.println("Suppression des " + documents.size() + " premiers documents terminée !");
    }
}
