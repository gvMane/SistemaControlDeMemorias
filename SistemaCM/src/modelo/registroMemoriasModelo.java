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

public class registroMemoriasModelo {

    public boolean lostFocus = false;
    public Connection conn;
    public String sSQL;

    public String lostFocusSQL(String matricula) throws SQLException {
        String data = "";
        try {
            conn = openClose.abrirConexion(conn);

            sSQL = "SELECT * FROM memorias WHERE matricula = '" + matricula + "'";

            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sSQL);
            while (rs.next()) {
                data = rs.getString(2);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            openClose.cerrarConexion(conn);
        }
        return data;
    }

    public ArrayList<docentesData> consultComboBoxSQL(int id) {

        ArrayList<docentesData> data = new ArrayList<docentesData>();
        try {
            conn = openClose.abrirConexion(conn);

            if (id != 0) {
                sSQL = "SELECT * FROM docentes WHERE idDocente NOT IN(" + id + ")";
            } else {
                sSQL = "SELECT * FROM docentes";
            }
            Statement stm = conn.createStatement();

            ResultSet rs = stm.executeQuery(sSQL);

            if (rs.next()) {

                do {
                    docentesData listTemporal = new docentesData();
                    listTemporal.setIdDocente(rs.getInt(1));
                    listTemporal.setNombre(rs.getString(2));
                    listTemporal.setaPaterno(rs.getString(3));
                    listTemporal.setaMaterno(rs.getString(4));
                    listTemporal.setEsAbstract(rs.getInt(5));
                    data.add(listTemporal);
                } while (rs.next());
                return data;
            } else {
                return null;
            }
        } catch (SQLException e) {
            JOptionPane.showInputDialog("Error en consultComboBox");
            return null;
        } finally {
            openClose.cerrarConexion(conn);
        }
    }

    public void agregarAlumnoSQL(alumnosData data) {

        try {
            conn = openClose.abrirConexion(conn);
            sSQL = "INSERT INTO alumnos(matricula, nombre, aPaterno, aMaterno, grado, carrera, generacion) values(?,?,?,?,?,?,?) ";

            PreparedStatement ps = conn.prepareStatement(sSQL);
            ps.setString(1, data.getMatricula());
            ps.setString(2, data.getNombre());
            ps.setString(3, data.getaPaterno());
            ps.setString(4, data.getaMaterno());
            ps.setString(5, data.getGrado());
            ps.setString(6, data.getCarrea());
            ps.setString(7, data.getGeneracion());
            ps.executeUpdate();

//            JOptionPane.showMessageDialog(null, "Se han insertado los datos");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            openClose.cerrarConexion(conn);
        }
    }

    public void agregarMemoriaSQL(registroMemoriasData dataMemoria,  String ruta) throws FileNotFoundException {
        try {
            File file = new File(ruta);
            FileInputStream input = new FileInputStream(file);

            conn = openClose.abrirConexion(conn);
            sSQL = "INSERT INTO memorias(matricula, tituloMemoria, fechaTerminacion, nombreEmpresa, idAsesorAcademico,"
                    + " nombreAsesorEmpresarial, idRevisorTecnico, idRevisorAbstract, archMemoria) values(?,?,?,?,?,?,?,?,?) ";

            PreparedStatement ps = conn.prepareStatement(sSQL);
            ps.setString(1, dataMemoria.getMatricula());
            ps.setString(2, dataMemoria.getTituloMemoria());
            ps.setDate(3, (Date) dataMemoria.getFechaTerminacion());
            ps.setString(4, dataMemoria.getNombreEmpresa());
            ps.setInt(5, dataMemoria.getIdAsesorAcademico());
            ps.setString(6, dataMemoria.getNombreAsesorEmpresarial());
            ps.setInt(7, dataMemoria.getIdRevisorTecnico());
            ps.setInt(8, dataMemoria.getIdRevisorAbstract());
            ps.setBlob(9, input);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Se han insertado los datos");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            openClose.cerrarConexion(conn);
        }
    }
}
