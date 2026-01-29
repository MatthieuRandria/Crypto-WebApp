package mg.crypto.model.commission;


import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Table(name = "commission")
public class Commission extends Dao {
    @Column(isPK = true)
    private int id_commission;
    @Column
    String type;
    @Column
    double valeur;

    // Commission Achat desc id
    public Commission getCommissionAchat(Connection connection){
        PreparedStatement preparedStatement = null;
        String sql="select * from commission where type='achat' order by id_commission desc  limit 1";
        try {
            preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                Commission commission=new Commission();
                commission.setId_commission(resultSet.getInt("id_commission"));
                commission.setType(resultSet.getString("type"));
                commission.setValeur(resultSet.getDouble("valeur"));
                return commission;
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }


    // Commission vente desc id
    public Commission getCommissionVente(Connection connection){
        List<Object> res=this.read("where type='vente' order by id_commission desc limit 1",connection);
        List<Commission> result = new ArrayList<Commission>();
        for(Object o:res){
            result.add((Commission)o);
        }
        return result.isEmpty()?null:result.get(0);
    }

    public void insert(Connection connection){
        PreparedStatement preparedStatement = null;
        String sql="insert into commission(type,valeur) values(?,?)";
        try {
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, type);
            preparedStatement.setDouble(2, valeur);

            preparedStatement.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }

    }
    public Commission() {}

    public Commission(int id_commission, String type, double valeur) {
        this.setId_commission(id_commission);
        this.setType(type);
        this.setValeur(valeur);
    }

    public Commission(String type, String valeur) {
        this.setType(type);
        this.setValeur(valeur);
    }

    public int getId_commission() {
        return id_commission;
    }

    public void setId_commission(int id_commission) {
        this.id_commission = id_commission;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        this.valeur = valeur;
    }

    public void setValeur(String a){
        this.setValeur(Double.parseDouble(a));
    }
}
