package mg.crypto.model.crypto;

import mg.crypto.model.connection.Connexion;
import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
//insertion
@Table(name="evolution_crypto")
public class EvolutionCrypto extends Dao {
    @Column(isPK = true)
    private int id_evolution_crypto;
    @Column
    private double prix;
    @Column
    private Timestamp updated_at;
    @Column
    private int id_crypto;
    private String nom_crypto;
    private String acronyme;

    public static EvolutionCrypto[] getALl(Connection connection) throws Exception{
        List<EvolutionCrypto> result=new ArrayList<>();
        PreparedStatement stmt=null;
        ResultSet res=null;
        boolean estOuvert=false;
        if(connection==null){
            connection=new Connexion().getConnection();
            estOuvert=true;
        }
        try{
            String sql="SELECT DISTINCT ON (id_crypto) * FROM v_evolution_crypto ORDER BY id_crypto, id_evolution_crypto DESC";
            stmt=connection.prepareStatement(sql);
            res=stmt.executeQuery();
            while (res.next()){
                EvolutionCrypto evolutionCrypto=new EvolutionCrypto();
                evolutionCrypto.setId_evolution_crypto(res.getInt("id_evolution_crypto"));
                evolutionCrypto.setId_crypto(res.getInt("id_crypto"));
                evolutionCrypto.setPrix(res.getDouble("prix"));
                evolutionCrypto.setUpdated_at(res.getTimestamp("updated_at"));
                evolutionCrypto.setNom_crypto(res.getString("nom_crypto"));
                evolutionCrypto.setAcronyme(res.getString("acronyme"));
                result.add(evolutionCrypto);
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
        return result.toArray(new EvolutionCrypto[0]);
    }

    //    generer aleatoirement le cours des crypto tous les 10s
    public static EvolutionCrypto[] genererPrix_aleatoire(Crypto[] cryptos){
        List<EvolutionCrypto> result=new ArrayList<>();
        Random random = new Random();
        for (Crypto crypto : cryptos){
            double randomValue = -0.05 + (0.10 * random.nextDouble()); // Génère un nombre entre -0.05 et 0.05
            EvolutionCrypto evolutionCrypto=new EvolutionCrypto();
            evolutionCrypto.setId_crypto(crypto.getId_crypto());
            evolutionCrypto.setPrix(crypto.getPrix_depart() + randomValue);
            evolutionCrypto.setNom_crypto(crypto.getNom_crypto());
            evolutionCrypto.setAcronyme(crypto.getAcronyme());
            result.add(evolutionCrypto);
        }
        return result.toArray(new EvolutionCrypto[0]);
    }

//    inserer les evolutions
    public static void insertEvolution(Connection connection, EvolutionCrypto[] evolutionCryptos) throws  Exception{
        try{
            for (int i = 0; i < evolutionCryptos.length; i++){
                evolutionCryptos[i].setUpdated_at(new Timestamp(System.currentTimeMillis()));
                evolutionCryptos[i].create(connection);

                // Synchronisation
                evolutionCryptos[i].setId_evolution_crypto(evolutionCryptos[i].getLastInsertedId(connection));
                evolutionCryptos[i].syncToFirebase(connection);
            }
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public static void deleteData(Connection connection) throws  Exception{
        boolean estOuvert=false;
        PreparedStatement stmt=null;
        if(connection==null){
            connection=new Connexion().getConnection();
            estOuvert=true;
        }
        try{
            String sql="DELETE FROM evolution_crypto \n" +
                    "WHERE id_evolution_crypto IN (\n" +
                    "    SELECT id_evolution_crypto FROM evolution_crypto \n" +
                    "    ORDER BY id_evolution_crypto asc\n" +
                    "    LIMIT 10\n" +
                    ");\n";
            stmt=connection.prepareStatement(sql);
            stmt.executeUpdate();
            System.out.println("Delete pouvaka mety");
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        finally{
            stmt.close();
            if(estOuvert==true){
                connection.close();
            }
        }
    }

    public EvolutionCrypto(String id_crypto, String prix) throws Exception{
        try{
            setId_cryptoString(id_crypto);
            setPrixString(prix);
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    public EvolutionCrypto(){}

    public int getId_evolution_crypto() {
        return id_evolution_crypto;
    }

    public void setId_evolution_crypto(int id_evolution_crypto) {
        this.id_evolution_crypto = id_evolution_crypto;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void setPrixString(String prix) {
        this.prix = Double.valueOf(prix);
    }

    public Timestamp getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Timestamp updated_at) {
        this.updated_at = updated_at;
    }

    public int getId_crypto() {
        return id_crypto;
    }

    public void setId_crypto(int id_crypto) {
        this.id_crypto = id_crypto;
    }

    public void setId_cryptoString(String id_crypto) {
        this.id_crypto = Integer.valueOf(id_crypto);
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
}
