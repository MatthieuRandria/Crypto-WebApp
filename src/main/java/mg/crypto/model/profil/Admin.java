package mg.crypto.model.profil;

import mg.crypto.model.crypto.Crypto;
import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;

import java.sql.Connection;
import java.util.List;

@Table(name="admin")
public class Admin extends Dao {
    @Column(isPK = true)
    private int id_admin;
    @Column
    private String nom;
    @Column
    private String email;
    @Column
    private String mdp;

    public Admin loginAdmin(Connection connection) throws  Exception{
        try{
            List<Object> obj=this.read(" where email='"+this.getEmail()+"' and mdp='"+this.getMdp()+"'", connection);
            if(obj.size()>0){
                Admin admin=(Admin)obj.get(0);
                return admin;
            }
            return null;
        }
        catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public Admin(String email, String mdp) {
        this.email = email;
        this.mdp = mdp;
    }

    public Admin(){}

    public int setId_admin() {
        return id_admin;
    }

    public void setId_admin(int id_admin) {
        this.id_admin = id_admin;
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
}
