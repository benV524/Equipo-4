package dao;

import modelo.Alumno;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import servicios.FactoriaServiciosImpl;

public class AlumnoDAO implements iCrudAlumno{

    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;
    public ArrayList<Alumno> findAll() throws Exception {
        ArrayList<Alumno> lista = new ArrayList<>();
        String sql = "SELECT id_alumno, nombres, apellidos, curso, rut FROM alumno";
        try {
            con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Alumno alum = new Alumno();
                alum.setIdAlumno(rs.getInt("id_alumno"));
                alum.setNombres(rs.getString("nombres"));
                alum.setApellidos(rs.getString("apellidos"));
                alum.setCurso(rs.getString("curso"));
                alum.setRut(rs.getString("rut"));
                lista.add(alum);
            }
        } catch (Exception e) {
            System.out.println("Error al listar alumnos: " + e.getMessage());
            throw e;
        } return lista;
    }
    // Aquí podrías agregar métodos extra como buscarPorRut(String rut) si lo necesitas después

    @Override
    public int create(Alumno a) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Alumno get(int id) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int update(Alumno a) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int delete(int id) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}