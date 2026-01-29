package mg.crypto.model.transaction;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import mg.crypto.model.sync.Operation;
import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;

import java.sql.*;

@Table(name="transaction")
public class Transaction extends Dao {
    @Column(isPK = true)
    private int id_transaction;
    @Column
    private int id_crypto;
    @Column
    private String type_transaction;
    @Column
    private double quantite;
    @Column
    private double prix_unitaire;
    @Column
    private Timestamp daty;
    @Column
    private int id_user;
    private String nom_crypto;
    private String acronyme_crypto;

    //    inserer achat ou vente
    public void insertTransaction(Connection connection) throws Exception{
        try{
            this.setDaty(new Timestamp(System.currentTimeMillis()));
            this.create(connection);

            // Synchronisation
            this.setId_transaction(this.getLastInsertedId(connection));
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(Timestamp.class, new TimestampAdapter())
                    .create();

            Operation operation = new Operation();
            operation.setAction("create");
            operation.setTable_type("transaction");
            operation.setTable_id(this.getId_transaction());
            operation.setData(gson.toJson(this));
            operation.create(connection);
        }
        catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }


    public Transaction(){}
    public int getId_transaction() {
        return id_transaction;
    }

    public void setId_transaction(int id_transaction) {
        this.id_transaction = id_transaction;
    }

    public int getId_crypto() {
        return id_crypto;
    }

    public void setId_crypto(int id_crypto) {
        this.id_crypto = id_crypto;
    }

    public String getType_transaction() {
        return type_transaction;
    }

    public void setType_transaction(String type_transaction) {
        this.type_transaction = type_transaction;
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

    public Timestamp getDaty() {
        return daty;
    }

    public void setDaty(Timestamp daty) {
        this.daty = daty;
    }

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }


    public String getNom_crypto() {
        return nom_crypto;
    }

    public void setNom_crypto(String nom_crypto) {
        this.nom_crypto = nom_crypto;
    }

    public String getAcronyme_crypto() {
        return acronyme_crypto;
    }

    public void setAcronyme_crypto(String acronyme_crypto) {
        this.acronyme_crypto = acronyme_crypto;
    }
}
