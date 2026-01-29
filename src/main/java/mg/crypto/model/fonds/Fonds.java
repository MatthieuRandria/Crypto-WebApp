package mg.crypto.model.fonds;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import mg.crypto.model.sync.Operation;
import mg.crypto.model.transaction.TimestampAdapter;
import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;


import java.sql.Connection;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Table(name="fonds")
public class Fonds extends Dao {
    @Column(isPK = true)
    private int id_fonds;
    @Column
    private double depot;
    @Column
    private double retrait;
    @Column
    private String status;
    @Column
    private Timestamp daty;
    @Column
    private int id_user;

//valider depot ou retrait => update une demande pour l'admin
public void validerDemande(Connection connection) throws Exception {
    try{
        this.setStatus("oui");
        this.update("status", "id_fonds", connection);

        System.out.println("Demande valide");

        // Synchronisation
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(Timestamp.class, new TimestampAdapter())
                .create();

        Operation operation = new Operation();
        operation.setAction("update");
        operation.setTable_type("fonds");
        operation.setTable_id(this.getId_fonds());
        Fonds fonds= (Fonds) this.read(" where id_fonds="+this.getId_fonds(), connection).stream().findFirst().orElse(null);
        operation.setData(gson.toJson(fonds));
        operation.create(connection);
    }
    catch(Exception e){
        e.printStackTrace();
    }
}

//get les listes demandes pour l'admin
    public Fonds[] getDemandes(Connection connection) throws Exception {
        try {
            List<Object> obj=this.read(" where status='non' order by daty desc", connection);
            if(obj.size()==0){
                return null;
            }
            List<Fonds> fonds=new ArrayList<>();
            for (Object o : obj) {
                Fonds fond=(Fonds) o;
                fonds.add(fond);
            }
            return fonds.toArray(new Fonds[0]);
        }
        catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    //get les listes demandes pour l'user
    public Fonds[] getHistoriqueDemandes(Connection connection) throws Exception {
        try {
            List<Object> obj=this.read("where id_user="+this.getId_user()+" order by daty desc", connection);
            List<Fonds> fonds=new ArrayList<>();
            for (Object o : obj) {
                Fonds fond=(Fonds) o;
                fonds.add(fond);
            }
            return fonds.toArray(new Fonds[0]);
        }
        catch(Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    // effectuer une demande de depot ou retrait par l'user
    public void insertDemande(Connection connection) throws Exception{
        try{
            this.setDaty(new Timestamp(System.currentTimeMillis()));
            this.create(connection);
            System.out.println("Demande effectue");

            // Synchronisation
            this.setId_fonds(this.getLastInsertedId(connection));
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(Timestamp.class, new TimestampAdapter())
                    .create();

            Operation operation = new Operation();
            operation.setAction("create");
            operation.setTable_type("fonds");
            operation.setTable_id(this.getId_fonds());
            operation.setData(gson.toJson(this));
            operation.create(connection);
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public Fonds(int id_user, String type_operation, String montant){
        setId_user(id_user);
        if(type_operation.equals("depot")){
            setDepotString(montant);
            setRetrait(0);
        }
        if(type_operation.equals("retrait")) {
            setRetraitString(montant);
            setDepot(0);
        }
    }

    public  Fonds(String id_fonds){
        setId_fondsString(id_fonds);
    }

    public Fonds(){}

    public int getId_fonds() {
        return id_fonds;
    }

    public void setId_fonds(int id_fonds) {
        this.id_fonds = id_fonds;
    }

    public void setId_fondsString(String id_fonds) {
        this.id_fonds = Integer.valueOf(id_fonds);
    }

    public double getDepot() {
        return depot;
    }

    public void setDepot(double depot) {
        this.depot = depot;
    }

    public void setDepotString(String depot) {
        this.depot =Double.valueOf(depot);
    }

    public double getRetrait() {
        return retrait;
    }

    public void setRetrait(double retrait) {
        this.retrait = retrait;
    }

    public void setRetraitString(String retrait) {
        this.retrait = Double.valueOf(retrait);
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getDaty() {
        return daty;
    }

    public void setDaty(Timestamp daty) {
        this.daty = daty;
    }

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }
}
