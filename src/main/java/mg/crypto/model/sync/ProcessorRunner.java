package mg.crypto.model.sync;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.gson.GsonBuilder;
import mg.crypto.model.connection.Connexion;
import mg.crypto.model.crypto.Crypto;
import mg.crypto.model.crypto.EvolutionCrypto;
import mg.crypto.model.transaction.TimestampAdapter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import javax.annotation.PostConstruct;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class ProcessorRunner {
    private static final Logger logger = LoggerFactory.getLogger(ProcessorRunner.class);
    private final FirebaseService syncProcessor;
    private final ExecutorService executorService = Executors.newFixedThreadPool(3); // 3 threads pour Sync, Ajout, Delete
    private static final AtomicReference<Crypto[]> cachedCryptos = new AtomicReference<>();

    public ProcessorRunner() throws Exception {
        FirebaseService syncTask = new FirebaseService();
        syncTask.setConnectionDB(new Connexion().getConnection());
        syncTask.setGson(new GsonBuilder()
                .registerTypeAdapter(Timestamp.class, new TimestampAdapter())
                .create());
        this.syncProcessor = syncTask;
    }

    @PostConstruct
    public void startBackgroundTasks() {
        // Thread pour la synchronisation Firebase
        executorService.submit(this::syncDatabaseTask);

        // Thread pour l'ajout de données
        executorService.submit(this::ajoutTask);

        // Thread pour la suppression de données
        executorService.submit(this::deleteTask);
    }

    private void syncDatabaseTask() {
        while (true) {
            try {
                syncProcessor.setDatabase(FirebaseService.initializeFirestore());
                if (syncProcessor.getDatabase() != null) {
                    logger.info("Base de données Firebase initialisée avec succès !!");
                    syncProcessor.processPendingTasks();
                }
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logger.error("Erreur dans la tâche de synchronisation", e);
                break;
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void ajoutTask() {
        while (true) {
            try {
                logger.info("Tâche d'ajout en cours...");
                // TODO: Ajoute ici ta logique pour insérer des données dans Firebase
                // Charger les cryptos une seule fois si elles ne sont pas encore en cache
                if (cachedCryptos.get() == null) {
                    synchronized (cachedCryptos) {
                        if (cachedCryptos.get() == null) {
                            logger.info("Chargement des cryptomonnaies en mémoire...");
                            cachedCryptos.set(new Crypto().getAll(this.syncProcessor.connectionDB));
                        }
                    }
                }
                // Utiliser le cache
                Crypto[] cryptos = cachedCryptos.get();
                EvolutionCrypto[] evolutionCryptos = EvolutionCrypto.genererPrix_aleatoire(cryptos);
                EvolutionCrypto.insertEvolution(this.syncProcessor.connectionDB, evolutionCryptos);

                Thread.sleep(10000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logger.error("Erreur dans la tâche d'ajout", e);
                break;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void deleteTask() {
        while (true) {
            try {
                syncProcessor.setDatabase(FirebaseService.initializeFirestore());
                logger.info("Tâche de suppression en cours...");
                // TODO: Ajoute ici ta logique pour supprimer des données dans Firebase
                EvolutionCrypto.deleteData(this.syncProcessor.connectionDB);
                this.syncProcessor.deleteFirstNDocuments("evolution_crypto","id_evolution_crypto",10);
                Thread.sleep(20000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logger.error("Erreur dans la tâche de suppression", e);
                break;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }


}
