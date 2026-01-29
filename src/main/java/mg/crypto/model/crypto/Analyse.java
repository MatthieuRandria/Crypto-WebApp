package mg.crypto.model.crypto;

import mg.crypto.model.connection.Connexion;


import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Analyse {
//    affcihage
    private int id_crypto;
    private String nom_crypto;
    private String acronyme;
    private double moyenne;
    private double premier_quartile;
    private  double max;
    private double min;
    private double ecart_type;
    //    pour les analyses
    private String type_analyse;
    private int[] id_cryptos;
    private Timestamp daty_min;
    private  Timestamp daty_max;

    //    analyse des cryptos
    public Analyse[] getAnalyse(Connection connection) throws Exception {
            boolean estOuvert=false;
            if(connection==null){
                connection=new Connexion().getConnection();
                estOuvert=true;
            }
            PreparedStatement stmt=null;
            ResultSet res=null;
            StringBuilder critere=new StringBuilder("select id_crypto, nom_crypto, acronyme");
            if(this.getType_analyse().equals("moyenne")){
                critere.append(", avg(prix) as moyenne");
            }
            if(this.getType_analyse().equals("premier_quartile")){
                critere.append(", percentile_cont(0.25) within group (order by prix) as premier_quartile");
            }
            if(this.getType_analyse().equals("max")){
                critere.append(", max(prix)");
            }
            if(this.getType_analyse().equals("min")){
                critere.append(", min(prix)");
            }
            if(this.getType_analyse().equals("ecart_type")){
                critere.append(", stddev_samp(prix) as ecart_type");
            }
            critere.append(" from v_evolution_crypto where 1=1");
            if(this.getId_cryptos()[0]!=0){
                int[] id_cryptos=this.getId_cryptos();
                critere.append(" and ( id_crypto="+ id_cryptos[0]);
                for(int i=1;i<this.getId_cryptos().length;i++){
                    critere.append(" or id_crypto="+id_cryptos[i]);
                }
                critere.append(")");
            }
            if(this.getDaty_min() != null){
                critere.append(" and updated_at>='"+this.getDaty_min()+"'");
            }
            if(this.getDaty_max() != null){
                critere.append(" and updated_at<='"+this.getDaty_max()+"'");
            }
            critere.append(" group by id_crypto, nom_crypto, acronyme order by id_crypto asc");
            String sql=critere.toString();
            System.out.println(sql);
            List<Analyse> result=new ArrayList<>();
        try{
            stmt=connection.prepareStatement(sql);
            res=stmt.executeQuery();
            while (res.next()){
                if(this.getType_analyse().equals("moyenne")){
                    Analyse analyse=new Analyse(res.getInt(1), res.getString(2), res.getString(3), res.getDouble(4), 0, 0, 0, 0);
                    result.add(analyse);
                }
                if(this.getType_analyse().equals("premier_quartile")){
                    Analyse analyse=new Analyse(res.getInt(1), res.getString(2), res.getString(3), 0, res.getDouble(4), 0, 0, 0);
                    result.add(analyse);
                }
                if(this.getType_analyse().equals("max")){
                    Analyse analyse=new Analyse(res.getInt(1), res.getString(2), res.getString(3), 0, 0, res.getDouble(4), 0, 0);
                    result.add(analyse);
                }
                if(this.getType_analyse().equals("min")){
                    Analyse analyse=new Analyse(res.getInt(1), res.getString(2), res.getString(3),0, 0, 0, res.getDouble(4), 0);
                    result.add(analyse);
                }
                if(this.getType_analyse().equals("ecart_type")){
                    Analyse analyse=new Analyse(res.getInt(1), res.getString(2), res.getString(3), 0, 0, 0, 0, res.getDouble(4));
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
        return result.toArray(new Analyse[0]);
    }

    public Analyse(int id_crypto, String nom_crypto, String acronyme, double moyenne, double premier_quartile, double max, double min, double ecart_type){
        setId_crypto(id_crypto);
        setNom_crypto(nom_crypto);
        setMoyenne(moyenne);
        setAcronyme(acronyme);
        setPremier_quartile(premier_quartile);
        setMax(max);
        setMin(min);
        setEcart_type(ecart_type);
    }

    public Analyse(String[] id_cryptos, String type_analyse, String daty_min, String daty_max) throws Exception{
        try{
            setId_cryptos(id_cryptos);
            setType_analyse(type_analyse);
            setDaty_min(daty_min);
            setDaty_max(daty_max);
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public Analyse(){}

    public double getMoyenne() {
        return moyenne;
    }

    public void setMoyenne(double moyenne) {
        this.moyenne = moyenne;
    }

    public double getPremier_quartile() {
        return premier_quartile;
    }

    public void setPremier_quartile(double premier_quartile) {
        this.premier_quartile = premier_quartile;
    }

    public double getMax() {
        return max;
    }

    public void setMax(double max) {
        this.max = max;
    }

    public double getMin() {
        return min;
    }

    public void setMin(double min) {
        this.min = min;
    }

    public double getEcart_type() {
        return ecart_type;
    }

    public void setEcart_type(double ecart_type) {
        this.ecart_type = ecart_type;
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
    public String getType_analyse() {
        return type_analyse;
    }

    public void setType_analyse(String type_analyse) {
        this.type_analyse = type_analyse;
    }

    public int[] getId_cryptos() {
        return id_cryptos;
    }

    public void setId_cryptos(int[] id_cryptos) {
        this.id_cryptos = id_cryptos;
    }

    public void setId_cryptos(String[] id_cryptos) {
        if(id_cryptos == null){
            this.id_cryptos=new int[1];
            this.id_cryptos[0]=0;
        }
        else{
            this.id_cryptos=new int[id_cryptos.length];
            for (int i = 0; i < id_cryptos.length; i++) {
                this.id_cryptos[i] = Integer.parseInt(id_cryptos[i]);
            }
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
