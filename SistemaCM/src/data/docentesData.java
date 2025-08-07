package data;

public class docentesData {

    public int idDocente;
    public String nombre;
    public String aPaterno;
    public String aMaterno;
    public int esAbstract;

    public docentesData() {
    }

    public docentesData(int idDocente, String nombre, String aPaterno, String aMaterno) {
        this.nombre = nombre;
        this.idDocente = idDocente;
        this.aPaterno = aPaterno;
        this.aMaterno = aPaterno;
    }

    @Override
    public String toString() {
        return idDocente + " " + nombre + " " + aPaterno + " " + aMaterno;
    }

    public docentesData(String nombre) {
        this.nombre = nombre;
    }

    public int getIdDocente() {
        return idDocente;
    }

    public void setIdDocente(int idDocente) {
        this.idDocente = idDocente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getaPaterno() {
        return aPaterno;
    }

    public void setaPaterno(String aPaterno) {
        this.aPaterno = aPaterno;
    }

    public String getaMaterno() {
        return aMaterno;
    }

    public void setaMaterno(String aMaterno) {
        this.aMaterno = aMaterno;
    }

    public int getEsAbstract() {
        return esAbstract;
    }

    public void setEsAbstract(int esAbstract) {
        this.esAbstract = esAbstract;
    }

}
