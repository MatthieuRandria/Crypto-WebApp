package mg.crypto.model.profil;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import mg.crypto.model.crypto.Crypto;
import mg.crypto.model.crypto.EvolutionCrypto;
import mg.crypto.model.fonds.DetailsFonds;
import mg.crypto.model.fonds.Fonds;
import mg.crypto.model.portefeuille.Portefeuille;
import mg.crypto.model.sync.Operation;
import mg.crypto.model.transaction.TimestampAdapter;
import mg.crypto.model.transaction.Transaction;
import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;

import java.sql.Connection;
import java.sql.Timestamp;
import java.util.List;

@Table(name="users")
public class User extends Dao {
    @Column(isPK = true)
    private int id_user;
    @Column
    private String nom;
    @Column
    private String email;
    @Column
    private String mdp;
    @Column
    private String sary;


    public void acheter(Connection connection, EvolutionCrypto evolutionCrypto, String quant) throws Exception{
        try{
                if(quant.equals("") || quant==null){
                    throw new Exception("Quantite manquant");
                }
                double quantite=Double.valueOf(quant);
//            verifier si j'ai les fonds necessaires pour acheter

            DetailsFonds detailsFonds=new DetailsFonds();
            detailsFonds.setId_user(this.getId_user());
            detailsFonds=detailsFonds.getFonds(connection);
            if(detailsFonds.getMontant_total() < (evolutionCrypto.getPrix() * quantite)){
                throw new Exception("Montant insuffisant");
            }
            else{
//                inserer transaction
                Transaction transaction=new Transaction();
                transaction.setId_crypto(evolutionCrypto.getId_crypto());
                transaction.setId_user(this.getId_user());
                transaction.setQuantite(quantite);
                transaction.setType_transaction("achat");
                transaction.setPrix_unitaire(evolutionCrypto.getPrix());
                transaction.setDaty(new Timestamp(System.currentTimeMillis()));
                transaction.setNom_crypto(evolutionCrypto.getNom_crypto());
                transaction.setAcronyme_crypto(evolutionCrypto.getAcronyme());
                transaction.insertTransaction(connection);

//                update portefeuille
                Portefeuille portefeuille= new Portefeuille();
                portefeuille.setId_crypto(evolutionCrypto.getId_crypto());
                portefeuille.setId_user(this.getId_user());
                portefeuille=portefeuille.isThereCrypto(connection);
                if(portefeuille == null) {
                    portefeuille=new Portefeuille();
                    portefeuille.setId_crypto(evolutionCrypto.getId_crypto());
                    portefeuille.setId_user(this.getId_user());
                    portefeuille.setQuantite(quantite);
                    portefeuille.setPrix_unitaire(evolutionCrypto.getPrix());
                    portefeuille.insertPortefeuille(connection);
                }
                else{
                    double old_quantite=portefeuille.getQuantite();
                    double new_quantite=old_quantite + quantite;
                    portefeuille.setQuantite(new_quantite);
                    portefeuille.updatePortefeuille(connection);
                }

//                update fonds
                Fonds fonds=new Fonds();
                fonds.setId_user(this.getId_user());
                fonds.setDepot(0);
                fonds.setRetrait(quantite * evolutionCrypto.getPrix());
                fonds.setDaty(new Timestamp(System.currentTimeMillis()));
                fonds.setStatus("oui");
                fonds.create(connection);
            }
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public void vendre(Connection connection, EvolutionCrypto evolutionCrypto, String quant) throws Exception{
        try{
                if(quant.equals("") || quant==null){
                    throw new Exception("Quantite manquant");
                }
                double quantite=Double.valueOf(quant);
//            verifier si j'ai les quantites necessaires a vendre
            Portefeuille portefeuille= new Portefeuille();
            portefeuille.setId_crypto(evolutionCrypto.getId_crypto());
            portefeuille.setId_user(this.getId_user());
            portefeuille=portefeuille.isThereCrypto(connection);
            if(portefeuille == null || portefeuille.getQuantite() < quantite){
                throw new Exception("Quantite insuffisante");
            }
            else{
//                inserer transaction
                Transaction transaction=new Transaction();
                transaction.setId_crypto(evolutionCrypto.getId_crypto());
                transaction.setId_user(this.getId_user());
                transaction.setQuantite(quantite);
                transaction.setType_transaction("vente");
                transaction.setPrix_unitaire(evolutionCrypto.getPrix());
                transaction.setDaty(new Timestamp(System.currentTimeMillis()));
                transaction.setNom_crypto(evolutionCrypto.getNom_crypto());
                transaction.setAcronyme_crypto(evolutionCrypto.getAcronyme());
                transaction.insertTransaction(connection);

//                update portefeuille
                double old_quantite=portefeuille.getQuantite();
                double new_quantite=old_quantite - quantite;
                portefeuille.setQuantite(new_quantite);
                portefeuille.updatePortefeuille(connection);

//                update fonds
                Fonds fonds=new Fonds();
                fonds.setId_user(this.getId_user());
                fonds.setDepot(quantite * evolutionCrypto.getPrix());
                fonds.setRetrait(0);
                fonds.setDaty(new Timestamp(System.currentTimeMillis()));
                fonds.setStatus("oui");
                fonds.create(connection);
            }
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public User loginUser(Connection connection) throws  Exception{
        try{
            List<Object> obj=this.read(" where email='"+this.getEmail()+"' and mdp='"+this.getMdp()+"'", connection);
            if(obj.size()>0){
                User user=(User)obj.get(0);
                return user;
            }
            return null;
        }
        catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public void inscription(Connection connection) throws Exception{
        try{
            this.create(connection);
            // Synchronisation
            this.setId_user(this.getLastInsertedId(connection));
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(Timestamp.class, new TimestampAdapter())
                    .create();

            Operation operation = new Operation();
            operation.setAction("create");
            operation.setTable_type("users");
            operation.setTable_id(this.getId_user());
            operation.setData(gson.toJson(this));
            operation.create(connection);
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public User[] getAll(Connection connection){
        try{
            return (User[]) this.getAll( connection);
        }
        catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public User(String email, String mdp) {
        setEmail(email);
        setMdp(mdp);
    }

    public User(){}

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMdp() {
        return mdp;
    }

    public void setMdp(String mdp) {
        this.mdp = mdp;
    }

    public String getSary() {
        return sary;
    }

    public void setSary(String sary) {
        this.sary = sary;
    }

}
