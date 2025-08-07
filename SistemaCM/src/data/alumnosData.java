package data;

/**
 *
 * @author emanu
 */
public class alumnosData {
    private String matricula;
    private String nombre;
    private String aPaterno;
    private String aMaterno;
    private String grado;
    private String carrea;
    private String generacion;

    public alumnosData() {
    }
    
    public alumnosData(String matricula, String nombre, String aPaterno, String aMaterno, String grado, String carrea, String generacion) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.aPaterno = aPaterno;
        this.aMaterno = aMaterno;
        this.grado = grado;
        this.carrea = carrea;
        this.generacion = generacion;
    }
    
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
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

    public String getGrado() {
        return grado;
    }

    public void setGrado(String grado) {
        this.grado = grado;
    }

    public String getCarrea() {
        return carrea;
    }

    public void setCarrea(String carrea) {
        this.carrea = carrea;
    }

    public String getGeneracion() {
        return generacion;
    }

    public void setGeneracion(String generacion) {
        this.generacion = generacion;
    }
}
