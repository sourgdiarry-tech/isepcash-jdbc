package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.InputStream;

public class ConnexionBD {
    public static Connection getConnection() {
        try {
            Properties props = new Properties();
            InputStream in = ConnexionBD.class.getClassLoader().getResourceAsStream("db.properties");
            props.load(in);
            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String pass = props.getProperty("db.password");
            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Erreur connexion : " + e.getMessage());
            return null;
        }
    }
}