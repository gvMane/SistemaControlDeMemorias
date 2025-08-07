package controller;

import data.*;
import java.io.FileNotFoundException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import modelo.registroMemoriasModelo;
import vistas.registrarMemoria;

public class registroMemoriasController{

    boolean lostFocus;
    String dataSql = null;
    registroMemoriasModelo modelo = new registroMemoriasModelo();

    public boolean lostFocus(String matricula) throws SQLException {

        dataSql = modelo.lostFocusSQL(matricula);

        if (matricula.equals(dataSql)) {
            lostFocus = true;
        } else {
            lostFocus = false;
        }

        return lostFocus;
    }

     public ArrayList<docentesData> consAsesorAcad(int id) {
        ArrayList<docentesData> data = modelo.consultComboBoxSQL(id);
        return data;
    }
    
    public void agregarAlumno(alumnosData data){

        modelo.agregarAlumnoSQL(data);
    }

    public void agregarMemoria(registroMemoriasData dataMemoria , String ruta) throws FileNotFoundException{
        modelo.agregarMemoriaSQL(dataMemoria, ruta);
    }

}
