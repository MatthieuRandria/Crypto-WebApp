package mg.crypto;

import com.google.gson.GsonBuilder;
import mg.crypto.model.connection.Connexion;
import mg.crypto.model.sync.FirebaseService;
import mg.crypto.model.transaction.TimestampAdapter;

import java.sql.Timestamp;

public class Main {
    public static void main(String[] args) throws Exception {
        FirebaseService syncTask = new FirebaseService();
        syncTask.setConnectionDB(new Connexion().getConnection());
        syncTask.setGson(new GsonBuilder()
                .registerTypeAdapter(Timestamp.class, new TimestampAdapter())
                .create());
        syncTask.setDatabase(FirebaseService.initializeFirestore());
        if (syncTask.getDatabase() != null) {
            syncTask.processPendingTasks();
        }


    }
}
