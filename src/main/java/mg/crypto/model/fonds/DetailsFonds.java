package mg.crypto.model.fonds;


import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;

import java.sql.Connection;
import java.util.List;

@Table(name="v_fonds")
public class DetailsFonds extends Fonds{
    @Column
    private double montant_total;
//    get fonds actuel
    public DetailsFonds getFonds(Connection connection) throws Exception{
        try {
            List<Object> obj=this.read(" where id_user="+this.getId_user(), connection);
            if(obj.size()>0){
                DetailsFonds details=(DetailsFonds)obj.get(0);
                return details;
            }
            return null;
        }
        catch(Exception e){
            e.printStackTrace();
            throw  e;
        }
    }

    public DetailsFonds(int id_user){
        setId_user(id_user);
    }

    public DetailsFonds(){}

    public double getMontant_total() {
        return montant_total;
    }

    public void setMontant_total(double montant_total) {
        this.montant_total = montant_total;
    }
}
