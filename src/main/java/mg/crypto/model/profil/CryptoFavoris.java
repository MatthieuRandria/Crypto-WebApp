package mg.crypto.model.profil;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import mg.crypto.model.sync.Operation;
import mg.crypto.model.transaction.TimestampAdapter;
import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;

import java.sql.Connection;
import java.sql.Timestamp;
import java.sql.Timestamp;

@Table(name = "favoris")
public class CryptoFavoris extends Dao {
    @Column(isPK = true)
    private int id_favoris;
    @Column
    private int id_user;
    @Column
    private int id_crypto;
    @Column
    private Timestamp daty;

    public void insertFavoris(Connection connection) throws Exception{
        try{
            this.setDaty(new Timestamp(System.currentTimeMillis()));
            this.create(connection);

            // Synchronisation
            this.setId_favoris(this.getLastInsertedId(connection));
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(Timestamp.class, new TimestampAdapter())
                    .create();

            Operation operation = new Operation();
            operation.setAction("create");
            operation.setTable_type("favoris");
            operation.setTable_id(this.getId_favoris());
            operation.setData(gson.toJson(this));
            operation.create(connection);
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public CryptoFavoris() {}

    public int getId_favoris() {
        return id_favoris;
    }

    public void setId_favoris(int id_favoris) {
        this.id_favoris = id_favoris;
    }

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

    public int getId_crypto() {
        return id_crypto;
    }

    public void setId_crypto(int id_crypto) {
        this.id_crypto = id_crypto;
    }

    public Timestamp getDaty() {
        return daty;
    }

    public void setDaty(Timestamp daty) {
        this.daty = daty;
    }
}
