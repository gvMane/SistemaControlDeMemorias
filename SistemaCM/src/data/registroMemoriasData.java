
package data;

import java.util.Date;


public class registroMemoriasData {
    private String matricula;
    private String tituloMemoria;
    private Date fechaTerminacion;
    private String nombreEmpresa;
    private int idAsesorAcademico;
    private String nombreAsesorEmpresarial;
    private int idRevisorTecnico;
    private int idRevisorAbstract;
    private String ruta;

    public registroMemoriasData() {
    }

    
    
    public registroMemoriasData(String matricula, String tituloMemoria, Date fechaTerminacion, String nombreEmpresa, int idAsesorAcademico, String nombreAsesorEmpresarial, int idRevisorTecnico, int idRevisorAbstract, String ruta) {
        this.matricula = matricula;
        this.tituloMemoria = tituloMemoria;
        this.fechaTerminacion = fechaTerminacion;
        this.nombreEmpresa = nombreEmpresa;
        this.idAsesorAcademico = idAsesorAcademico;
        this.nombreAsesorEmpresarial = nombreAsesorEmpresarial;
        this.idRevisorTecnico = idRevisorTecnico;
        this.idRevisorAbstract = idRevisorAbstract;
    }
    
    

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricuña) {
        this.matricula = matricuña;
    }

    public String getTituloMemoria() {
        return tituloMemoria;
    }

    public void setTituloMemoria(String tituloMemoria) {
        this.tituloMemoria = tituloMemoria;
    }

    public Date getFechaTerminacion() {
        return fechaTerminacion;
    }

    public void setFechaTerminacion(Date fechaTerminacion) {
        this.fechaTerminacion = fechaTerminacion;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public int getIdAsesorAcademico() {
        return idAsesorAcademico;
    }

    public void setIdAsesorAcademico(int idAsesorAcademico) {
        this.idAsesorAcademico = idAsesorAcademico;
    }

    public String getNombreAsesorEmpresarial() {
        return nombreAsesorEmpresarial;
    }

    public void setNombreAsesorEmpresarial(String nombreAsesorEmpresarial) {
        this.nombreAsesorEmpresarial = nombreAsesorEmpresarial;
    }

    public int getIdRevisorTecnico() {
        return idRevisorTecnico;
    }

    public void setIdRevisorTecnico(int idRevisorTecnico) {
        this.idRevisorTecnico = idRevisorTecnico;
    }

    public int getIdRevisorAbstract() {
        return idRevisorAbstract;
    }

    public void setIdRevisorAbstract(int idRevisorAbstract) {
        this.idRevisorAbstract = idRevisorAbstract;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }
    
    
    
}
