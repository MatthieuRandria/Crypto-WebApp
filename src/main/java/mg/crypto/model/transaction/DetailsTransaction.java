package mg.crypto.model.transaction;

import mg.crypto.model.portefeuille.DetailsPortefeuille;
import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;

import java.sql.Connection;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Table(name="v_transaction")
public class DetailsTransaction extends Dao {
    @Column
    private int id_user;
    @Column
    private String nom, email;
    @Column
    private int id_crypto;
    @Column
    private String nom_crypto, acronyme, type_transaction;
    @Column
    private double quantite, prix_unitaire, montant_total;
    @Column
    private Timestamp daty;
    private Timestamp daty_min, daty_max;

    public DetailsTransaction[] getListeTransactions(Connection connection) throws Exception{
        try{
            List<Object> obj=null;
            String critere=" where 1=1";
            if(this.getId_crypto() != 0){
                critere+=" and id_crypto="+this.getId_crypto();
            }
            if(this.getId_user() != 0){
                critere+=" and id_user="+this.getId_user();
            }
            if(this.getDaty_min() != null){
                critere+=" and daty>='"+this.getDaty_min()+"'";
            }
            if(this.getDaty_max() != null){
                critere+=" and daty<='"+this.getDaty_max()+"'";
            }
            if(this.getType_transaction() != null){
                critere+=" and type_transaction='"+this.getType_transaction()+"'";
            }
            critere+=" order by daty desc";
            obj=this.read(critere,connection);
            List<DetailsTransaction> result=new ArrayList<>();
            for (Object o : obj){
                result.add((DetailsTransaction) o);
            }
            return result.toArray(new DetailsTransaction[0]);
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public  DetailsTransaction(String id_crypto, String id_user, String daty_min, String daty_max, String type_transaction) throws Exception{
        try{
            setId_crypto(id_crypto);
            setId_user(id_user);
            setDaty_min(daty_min);
            setDaty_max(daty_max);
            setType_transaction(type_transaction);
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public DetailsTransaction() {}

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

    public void setId_user(String id_user) {
        if(id_user=="" || id_user == null){
            this.id_user=0;
        }
        else{
            this.id_user = Integer.parseInt(id_user);
        }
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

    public int getId_crypto() {
        return id_crypto;
    }

    public void setId_crypto(int id_crypto) {
        this.id_crypto = id_crypto;
    }

    public void setId_crypto(String id_crypto) {
        if(id_crypto=="" || id_crypto == null){
            this.id_crypto=0;
        }
        else{
            this.id_crypto = Integer.parseInt(id_crypto);
        }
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

    public String getType_transaction() {
        return type_transaction;
    }

    public void setType_transaction(String type_transaction) {
        if(type_transaction == "" || type_transaction == null){
            this.type_transaction = null;
        }
        else{
            this.type_transaction = type_transaction;
        }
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

    public double getMontant_total() {
        return montant_total;
    }

    public void setMontant_total(double montant_total) {
        this.montant_total = montant_total;
    }

    public Timestamp getDaty() {
        return daty;
    }

    public void setDaty(Timestamp daty) {
        this.daty = daty;
    }

    public void setDaty(String daty) throws Exception{
        try{
            if(daty == "" || daty == null){
                this.daty=null;
            }
            else{
                LocalDateTime localDateTime=LocalDateTime.parse(daty);
                this.daty = Timestamp.valueOf(localDateTime);
            }
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public Timestamp getDaty_min() {
        return daty_min;
    }

    public void setDaty_min(Timestamp date_min) {
        this.daty_min = date_min;
    }

    public void setDaty_min(String daty_min) throws Exception{
        try{
            if(daty_min == "" || daty_min == null){
                this.daty_min=null;
            }
            else{
                LocalDateTime localDateTime=LocalDateTime.parse(daty_min);
                this.daty_min = Timestamp.valueOf(localDateTime);
            }
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public Timestamp getDaty_max() {
        return daty_max;
    }

    public void setDaty_max(Timestamp daty_max) {
        this.daty_max = daty_max;
    }

    public void setDaty_max(String daty_max) throws Exception{
        try{
            if(daty_max == "" || daty_max == null){
                this.daty_max=null;
            }
            else{
                LocalDateTime localDateTime=LocalDateTime.parse(daty_max);
                this.daty_max = Timestamp.valueOf(localDateTime);
            }
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }
}
