package mg.crypto.model.crypto;


import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;

import java.sql.Connection;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

//affichage
@Table(name="v_evolution_crypto")
public class Graphe extends Dao {
    @Column(isPK = true)
    private int id_evolution_crypto;
    @Column
    private double prix;
    @Column
    private Timestamp updated_at;
    @Column
    private int id_crypto;
    @Column
    private String nom_crypto;
    @Column
    private String acronyme;

    //    evolution graphique d'un crypto
    public Graphe[] getByIdCrypto(Connection connection) {
        try{
            List<Object> obj=this.read(" where id_crypto="+this.getId_crypto()+" order by updated_at asc", connection);
            if(obj.size()==0){
                return null;
            }
            List<Graphe> cryptos=new ArrayList<>();
            for (Object o : obj) {
                Graphe crypto=(Graphe) o;
                cryptos.add(crypto);
            }
            return cryptos.toArray(new Graphe[0]);
        }
        catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public Graphe(String id_crypto){
        setId_crypto(id_crypto);
    }

    public Graphe(){}

    public int getId_evolution_crypto() {
        return id_evolution_crypto;
    }

    public void setId_evolution_crypto(int id_evolution_crypto) {
        this.id_evolution_crypto = id_evolution_crypto;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public Timestamp getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Timestamp updated_at) {
        this.updated_at = updated_at;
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
}
