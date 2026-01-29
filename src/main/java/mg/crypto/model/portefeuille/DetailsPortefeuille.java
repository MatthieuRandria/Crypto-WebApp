package mg.crypto.model.portefeuille;


import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

@Table(name="v_portefeuille")
public class DetailsPortefeuille extends Dao {
    @Column
    private int id_crypto;
    @Column
    private int id_user;
    @Column
    private String nom_crypto;
    @Column
    private String acronyme;
    @Column
    private double quantite;

    public DetailsPortefeuille[] getPortefeuille(Connection connection) throws Exception {
        try{
            List<Object> obj=this.read(" where id_user="+this.getId_user(),connection);
            List<DetailsPortefeuille> result=new ArrayList<>();
            for (Object o : obj){
                result.add((DetailsPortefeuille) o);
            }
            return result.toArray(new DetailsPortefeuille[0]);
        }
        catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public DetailsPortefeuille(int id_user){
        setId_user(id_user);
    }

    public DetailsPortefeuille(String id_user){
        setId_user(id_user);
    }

    public void setId_user(String id_user) {
         setId_user(Integer.valueOf(id_user));
    }

    public DetailsPortefeuille(){}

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

    public double getQuantite() {
        return quantite;
    }

    public void setQuantite(double quantite) {
        this.quantite = quantite;
    }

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
}
