package modelo;

import connectionDB.ConexionMySQL;
import connectionDB.openClose;
import data.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class consultaMemoriaModelo {

    public boolean lostFocus = false;
    public Connection conn;
    public String sSQL;

    public ArrayList<consultaMemoriaData> llenarTablaSQL() {
        ArrayList<consultaMemoriaData> data = new ArrayList<consultaMemoriaData>();
        try {

            conn = openClose.abrirConexion(conn);

            sSQL = "SELECT * FROM memorias";

            Statement stm = conn.createStatement();

            ResultSet rs = stm.executeQuery(sSQL);

            if (rs.next()) {

                do {
                    consultaMemoriaData listTemporal = new consultaMemoriaData();
                    listTemporal.setIdMemoria(rs.getInt(1));
                    listTemporal.setMatricula(rs.getString(2));
                    listTemporal.setTituloMemoria(rs.getString(3));

                    data.add(listTemporal);
                } while (rs.next());
                return data;
            } else {
                return null;
            }
        } catch (SQLException e) {
            JOptionPane.showInputDialog("Error en llenarTablaSQL");
            return null;
        } finally {
            openClose.cerrarConexion(conn);
        }
    }

}
