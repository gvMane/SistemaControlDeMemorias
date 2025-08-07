/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import data.loginData;
import java.sql.*;


import connectionDB.ConexionMySQL;

/**
 *
 * @author emanu
 */
public class loginModelo {
    
  // Instancias la clase que hemos creado anteriormente
    public ConexionMySQL SQL = new ConexionMySQL();
// Llamas al método que tiene la clase y te devuelve una conexión
    public Connection conn = SQL.conectarMySQL();
// Query que usarás para hacer lo que necesites
//private String sSQL =   "";
    public String sSQL;
//sSQL = "SELECT * FROM alumnos where = '57241100002'";
// PreparedStatement

    public  loginData validarUsuarioSQL(String user, String pass) {

        loginData data = new loginData();
        try {
            
            sSQL = "SELECT * FROM usuarios where usuario = '"+ user +"'";
   
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sSQL);
            while (rs.next()) {

                data.setUsuario(rs.getString(2));
                data.setPassword(rs.getString(3));

            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return data;
    }
}
