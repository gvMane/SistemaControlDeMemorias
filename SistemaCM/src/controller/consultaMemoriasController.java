package controller;

import data.consultaMemoriaData;
import java.util.ArrayList;
import modelo.consultaMemoriaModelo;

public class consultaMemoriasController {

    consultaMemoriaModelo modelo = new consultaMemoriaModelo();

    public ArrayList<consultaMemoriaData> llenarTablaController() {

        ArrayList<consultaMemoriaData> data = modelo.llenarTablaSQL();
        return data;

    }

}
