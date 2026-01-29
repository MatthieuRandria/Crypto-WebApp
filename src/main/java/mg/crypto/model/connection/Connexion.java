package mg.crypto.model.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class Connexion {
    private Connection connection;

    public Connection getConnection() {
        return connection;
    }

    public void setConnection(Connection connection) {
        this.connection=connection;
    }
    public Connexion()throws Exception{
        Connection conn = null;
        try {
            Class.forName("org.postgresql.Driver");
            String url="jdbc:postgresql://cryp-postgres:5432/crypto";
            String user ="postgres";
            String password = "postgres";
            conn = DriverManager.getConnection(url, user, password);
//            conn.setAutoCommit(false);
            setConnection(conn);
        }
        catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
}

