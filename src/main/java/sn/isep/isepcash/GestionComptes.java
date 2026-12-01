package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class GestionComptes {
    public static void afficherComptes() {
        try {
            Connection conn = ConnexionBD.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM compte ORDER BY numero");
            while (rs.next()) {
                System.out.println(rs.getString("numero") + " - " + rs.getString("titulaire") + " - " + rs.getString("type") + " : " + rs.getDouble("solde"));
            }
            conn.close();
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}