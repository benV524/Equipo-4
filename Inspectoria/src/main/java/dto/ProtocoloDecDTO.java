package dto;

public class ProtocoloDecDTO {

    private int idDec;
    private int idAlumno;
    private int idFuncionario;
    private Integer idCausa;

    private String fechaHora;
    private String lugar;
    private String sububicacion;

    private String descripcion;
    private String evidencia;

    private String estado;
    private String resolucion;

    // ===== CONSTRUCTORES =====

    public ProtocoloDecDTO() {
    }

    public ProtocoloDecDTO(int idDec, int idAlumno, int idFuncionario, Integer idCausa,
                            String fechaHora, String lugar, String sububicacion,
                            String descripcion, String evidencia,
                            String estado, String resolucion) {

        this.idDec = idDec;
        this.idAlumno = idAlumno;
        this.idFuncionario = idFuncionario;
        this.idCausa = idCausa;
        this.fechaHora = fechaHora;
        this.lugar = lugar;
        this.sububicacion = sububicacion;
        this.descripcion = descripcion;
        this.evidencia = evidencia;
        this.estado = estado;
        this.resolucion = resolucion;
    }

    // ===== GETTERS Y SETTERS =====

    public int getIdDec() {
        return idDec;
    }

    public void setIdDec(int idDec) {
        this.idDec = idDec;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }

    public int getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(int idFuncionario) {
        this.idFuncionario = idFuncionario;
    }

    public Integer getIdCausa() {
        return idCausa;
    }

    public void setIdCausa(Integer idCausa) {
        this.idCausa = idCausa;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getSububicacion() {
        return sububicacion;
    }

    public void setSububicacion(String sububicacion) {
        this.sububicacion = sububicacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEvidencia() {
        return evidencia;
    }

    public void setEvidencia(String evidencia) {
        this.evidencia = evidencia;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    // ===== TOSTRING =====

    @Override
    public String toString() {
        return "ProtocoloDecDTO{" +
                "idDec=" + idDec +
                ", idAlumno=" + idAlumno +
                ", idFuncionario=" + idFuncionario +
                ", idCausa=" + idCausa +
                ", fechaHora='" + fechaHora + '\'' +
                ", lugar='" + lugar + '\'' +
                ", sububicacion='" + sububicacion + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", evidencia='" + evidencia + '\'' +
                ", estado='" + estado + '\'' +
                ", resolucion='" + resolucion + '\'' +
                '}';
    }
}
