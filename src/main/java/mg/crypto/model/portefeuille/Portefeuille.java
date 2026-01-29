package mg.crypto.model.portefeuille;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import mg.crypto.model.sync.Operation;
import mg.crypto.model.transaction.TimestampAdapter;
import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;

import java.sql.Connection;
import java.sql.Timestamp;
import java.util.List;

@Table(name="portefeuille")
public class Portefeuille extends Dao {
    @Column(isPK = true)
    private int id_portefeuille;
    @Column
    private int id_crypto;
    @Column
    private int id_user;
    @Column
    private double quantite;
    @Column
    private double prix_unitaire;

//    voir si ce crypto existe dans son portefeuille pour savoir si update ou insert
    public Portefeuille isThereCrypto(Connection connection) throws Exception {
        try{
            List<Object> obj=this.read(" where id_crypto="+this.getId_crypto()+" and id_user="+this.getId_user(), connection);
            if(obj.size()>0){
                Portefeuille portefeuille=(Portefeuille) obj.get(0);
                return portefeuille;
            }
            return null;
        }
        catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public void updatePortefeuille(Connection connection) throws Exception {
        try{
            this.update("quantite", "id_crypto, id_user", connection);
            System.out.println("Portefeuille mis ajour");

            // Synchronisation
//            this.setId_portefeuille(this.getLastInsertedId("id_portefeuille",connection));
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(Timestamp.class, new TimestampAdapter())
                    .create();

            Operation operation = new Operation();
            operation.setAction("update");
            operation.setTable_type("portefeuille");
            operation.setTable_id(this.getId_portefeuille());
            operation.setData(gson.toJson(this));
            operation.create(connection);
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public void insertPortefeuille(Connection connection) throws Exception {
        try{
            this.create(connection);
            System.out.println("Portefeuille cree");

            // Synchronisation
            this.setId_portefeuille(this.getLastInsertedId("id_portefeuille",connection));
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(Timestamp.class, new TimestampAdapter())
                    .create();

            Operation operation = new Operation();
            operation.setAction("create");
            operation.setTable_type("portefeuille");
            operation.setTable_id(this.getId_portefeuille());
            operation.setData(gson.toJson(this));
            operation.create(connection);
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public Portefeuille() {}

    public int getId_crypto() {
        return id_crypto;
    }

    public void setId_crypto(int id_crypto) {
        this.id_crypto = id_crypto;
    }

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

    public double getQuantite() {
        return quantite;
    }

    public void setQuantite(double quantite) {
        this.quantite = quantite;
    }

    public double getPrix_unitaire() {
        return prix_unitaire;
    }


    public void setPrix_unitaire(double prix_unitaire) {
        this.prix_unitaire = prix_unitaire;
    }


    public int getId_portefeuille() {
        return id_portefeuille;
    }

    public void setId_portefeuille(int id_portefeuille) {
        this.id_portefeuille = id_portefeuille;
    }

}
