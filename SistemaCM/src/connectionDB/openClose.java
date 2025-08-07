
package connectionDB;

import connectionDB.ConexionMySQL;
import java.sql.Connection;
import java.sql.SQLException;

public class openClose {

    private static final ConexionMySQL SQL = new ConexionMySQL();

    public static Connection abrirConexion(Connection conn) throws SQLException {
        if (conn == null || conn.isClosed()) {
            conn = SQL.conectarMySQL();
        }
        return conn;
    }

    public static void cerrarConexion(Connection conn) {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
