package modelo;

public class Alumno {

    private int idAlumno;
    private String nombres;
    private String apellidos;
    private String curso;
    private String rut;
    
    public Alumno() {
    }
    public Alumno(int idAlumno, String nombres, String apellidos, String curso, String rut) {
        this.idAlumno = idAlumno;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.curso = curso;
        this.rut = rut;
    }


    public int getIdAlumno() {
        return idAlumno;
    }
    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }
    public String getNombres() {
        return nombres;
    }
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }
    public String getRut() {
        return rut;
    }
    public void setRut(String rut) {
        this.rut = rut;
    }
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
    @Override
    public String toString() {
        return "Alumno{" + "id=" + idAlumno + ", nombre=" + nombres + " " + apellidos + ", curso=" + curso + '}';
    }
}