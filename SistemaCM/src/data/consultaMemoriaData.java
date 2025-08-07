package data;

public class consultaMemoriaData {

    private int idMemoria;
    private String matricula;
    private String tituloMemoria;

    public consultaMemoriaData() {
    }

    public consultaMemoriaData(int idMemoria, String matricula, String tituloMemoria) {
        this.idMemoria = idMemoria;
        this.matricula = matricula;
        this.tituloMemoria = tituloMemoria;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getTituloMemoria() {
        return tituloMemoria;
    }

    public void setTituloMemoria(String tituloMemoria) {
        this.tituloMemoria = tituloMemoria;
    }

    public int getIdMemoria() {
        return idMemoria;
    }

    public void setIdMemoria(int idMemoria) {
        this.idMemoria = idMemoria;
    }

}
