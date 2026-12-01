package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class GestionComptes {

    private ConnexionBD bd;

    public GestionComptes(ConnexionBD bd) {
        this.bd = bd;
    }

    private int executer(String sql) {
        try (Connection cx = bd.ouvrir();
             Statement st = cx.createStatement()) {
            return st.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return 0;
        }
    }

    public void creerTable() {
        executer("DROP TABLE IF EXISTS compte");
        executer("CREATE TABLE compte (numero VARCHAR(9) PRIMARY KEY, titulaire VARCHAR(80) NOT NULL, type CHAR(3) NOT NULL, solde BIGINT NOT NULL DEFAULT 0)");
        System.out.println("Table creee !");
    }

    public List<String> colonnes() {
        List<String> liste = new ArrayList<>();
        try (Connection cx = bd.ouvrir();
             Statement st = cx.createStatement();
             ResultSet rs = st.executeQuery("SHOW COLUMNS FROM compte")) {
            while (rs.next()) {
                liste.add(rs.getString("Field") + " " + rs.getString("Type"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return liste;
    }
}