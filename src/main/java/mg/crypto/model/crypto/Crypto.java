package mg.crypto.model.crypto;


import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;
import org.checkerframework.checker.units.qual.C;

import java.sql.Connection;

@Table(name="crypto")
public class Crypto extends Dao {
    @Column(isPK = true)
    private int id_crypto;
    @Column
    private String nom_crypto;
    @Column
    private String acronyme;
    @Column
    private double prix_depart;

//    Liste crypto avec prix de depart
    public Crypto[] getAll(Connection connection){
        try{
             return (Crypto[]) this.read("", connection).toArray(new Crypto[]{});
        }
        catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public Crypto(){}

    public int getId_crypto() {
        return id_crypto;
    }

    public void setId_crypto(int id_crypto) {
        this.id_crypto = id_crypto;
    }

    public String getNom_crypto() {
        return nom_crypto;
    }

    public void setNom_crypto(String nom_crypto) {
        this.nom_crypto = nom_crypto;
    }

    public String getAcronyme() {
        return acronyme;
    }

    public void setAcronyme(String acronyme) {
        this.acronyme = acronyme;
    }

    public double getPrix_depart() {
        return prix_depart;
    }

    public void setPrix_depart(double prix_depart) {
        this.prix_depart = prix_depart;
    }
}
