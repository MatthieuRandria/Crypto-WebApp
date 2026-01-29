package mg.crypto.model.commission;

import mg.crypto.model.connection.Connexion;
import mg.crypto.model.crypto.Analyse;
import mg.crypto.model.transaction.DetailsTransaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AnalyseCommission {
//    pour l'analyse
    private int id_crypto;
    private String type_analyse;
    private Timestamp daty_min;
    private Timestamp daty_max;

    public AnalyseCommission[] getAnalyseCommission(Connection connection, String type) throws Exception{
        try{
            boolean estOuvert=false;
            if(connection==null){
                connection=new Connexion().getConnection();
                estOuvert=true;
            }
            PreparedStatement stmt=null;
            ResultSet res=null;
            StringBuilder critere=new StringBuilder("select id_crypto, nom_crypto");
            if(this.getType_analyse().equals("somme")){
                critere.append(", sum(commission) as somme");
            }
            if(this.getType_analyse().equals("moyenne")){
                critere.append(", avg(commission) as moyenne");
            }
            if(type.equals("achat")){
                critere.append(" from v_analyse_achat where 1=1");
            }
            if(type.equals("vente")){
                critere.append(" from v_analyse_vente where 1=1");
            }
            if(this.getId_crypto()!=0){
                critere.append(" and id_crypto="+ this.getId_crypto());
            }
            if(this.getDaty_min() != null){
                critere.append(" and daty>='"+this.getDaty_min()+"'");
            }
            if(this.getDaty_max() != null){
                critere.append(" and daty<='"+this.getDaty_max()+"'");
            }
            critere.append(" group by id_crypto, nom_crypto order by id_crypto asc");
            String sql=critere.toString();
            System.out.println(sql);
            List<AnalyseCommission> result=new ArrayList<>();
            try{
                stmt=connection.prepareStatement(sql);
                res=stmt.executeQuery();
                while (res.next()){
                    if(this.getType_analyse().equals("somme")){
                        AnalyseCommission analyse=new AnalyseCommission(res.getInt(1), res.getString(2), res.getDouble(3), 0);
                        result.add(analyse);
                    }
                    if(this.getType_analyse().equals("moyenne")){
                        AnalyseCommission analyse=new AnalyseCommission(res.getInt(1), res.getString(2), 0, res.getDouble(3));
                        result.add(analyse);
                    }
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
            return result.toArray(new AnalyseCommission[0]);
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public AnalyseCommission(String id_crypto, String type_analyse, String daty_min, String daty_max) throws Exception {
        try{
            setId_crypto(id_crypto);
            setType_analyse(type_analyse);
            setDaty_min(daty_min);
            setDaty_max(daty_max);
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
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

    public String getType_analyse() {
        return type_analyse;
    }

    public void setType_analyse(String type_analyse) {
        this.type_analyse = type_analyse;
    }

    public Timestamp getDaty_min() {
        return daty_min;
    }

    public void setDaty_min(Timestamp daty_min) {
        this.daty_min = daty_min;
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
    //    resultat
    private String nom_crypto;
    private double somme;
    private double moyenne;

    public AnalyseCommission(int id_crypto, String nom_crypto, double somme, double moyenne){
        setId_crypto(id_crypto);
        setNom_crypto(nom_crypto);
        setSomme(somme);
        setMoyenne(moyenne);
    }

    public String getNom_crypto() {
        return nom_crypto;
    }

    public void setNom_crypto(String nom_crypto) {
        this.nom_crypto = nom_crypto;
    }

    public double getSomme() {
        return somme;
    }

    public void setSomme(double somme) {
        this.somme = somme;
    }

    public double getMoyenne() {
        return moyenne;
    }

    public void setMoyenne(double moyenne) {
        this.moyenne = moyenne;
    }
}
