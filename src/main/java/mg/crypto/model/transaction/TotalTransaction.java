package mg.crypto.model.transaction;

import mg.crypto.model.commission.AnalyseCommission;
import mg.crypto.model.connection.Connexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TotalTransaction {
    private int id_user;
    private String nom;
    private double total_achat;
    private double total_vente;
    private double valeur_portefeuille;
    private Timestamp daty_max;

    public TotalTransaction[] getTotalTransactions(Connection connection) throws Exception{
        try{
            boolean estOuvert=false;
            if(connection==null){
                connection=new Connexion().getConnection();
                estOuvert=true;
            }
            PreparedStatement stmt=null;
            ResultSet res=null;

            StringBuilder critere1=new StringBuilder("select id_user, nom, sum(montant_total) from v_transaction where type_transaction='achat'");
            StringBuilder critere2=new StringBuilder("select id_user, nom, sum(montant_total) from v_transaction where type_transaction='vente'");
            if(this.getDaty_max() != null){
                critere1.append(" and daty<='"+this.getDaty_max()+"'");
                critere2.append(" and daty<='"+this.getDaty_max()+"'");
            }
            critere1.append(" group by id_user, nom order by id_user asc");
            critere2.append(" group by id_user, nom order by id_user asc");
            String sql1=critere1.toString();
            String sql2=critere2.toString();
            System.out.println(sql1);
            System.out.println(sql2);

            List<TotalTransaction> result=new ArrayList<>();
            try{
//                totql achat
                stmt=connection.prepareStatement(sql1);
                res=stmt.executeQuery();
                while (res.next()){
                    TotalTransaction total=new TotalTransaction();
                    total.setId_user(res.getInt(1));
                    total.setNom(res.getString(2));
                    total.setTotal_achat(res.getDouble(3));
                    result.add(total);
                }

//                total vente
                stmt=connection.prepareStatement(sql2);
                res=stmt.executeQuery();
                int i=0;
                while (res.next()){
                    result.get(i).setTotal_vente(res.getDouble(3));
                    i++;
                }

//                total valeur portefeuille
                for (TotalTransaction t : result){
                    t.setValeur_portefeuille(t.getTotal_achat()-t.getTotal_vente());
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw e;
            }
            finally{
                res.close();
                stmt.close();
                if(estOuvert==true){
                    connection.close();
                }
            }
            return result.toArray(new TotalTransaction[0]);
        }
        catch (Exception e){
            e.printStackTrace();
            throw  e;
        }

    }

    public TotalTransaction(String daty_max) throws Exception{
        setDaty_max(daty_max);
    }

    public TotalTransaction() {}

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

    public double getTotal_achat() {
        return total_achat;
    }

    public void setTotal_achat(double total_achat) {
        this.total_achat = total_achat;
    }

    public double getTotal_vente() {
        return total_vente;
    }

    public void setTotal_vente(double total_vente) {
        this.total_vente = total_vente;
    }

    public double getValeur_portefeuille() {
        return valeur_portefeuille;
    }

    public void setValeur_portefeuille(double valeur_portefeuille) {
        this.valeur_portefeuille = valeur_portefeuille;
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
