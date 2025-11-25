package dao;

import modelo.ProtocoloDec;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import servicios.FactoriaServiciosImpl;

public class ProtocoloDecDAO implements iProtocoloCRUD {
    
    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;
    @Override
    public int create(ProtocoloDec p) throws Exception {
        String sql = "INSERT INTO protocolo_dec (id_alumno, id_funcionario, id_causa, fecha_hora, lugar, sububicacion, descripcion, evidencia, estado, resolucion) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps = con.prepareStatement(sql);
        ps.setInt(1, p.getIdAlumno());
        ps.setInt(2, p.getIdFuncionario());
        if (p.getIdCausa() > 0) ps.setInt(3, p.getIdCausa());
        else ps.setNull(3, java.sql.Types.INTEGER);
        
        ps.setTimestamp(4, p.getFechaHora());
        ps.setString(5, p.getLugar());
        ps.setString(6, p.getSububicacion());
        ps.setString(7, p.getDescripcion());
        ps.setString(8, p.getEvidencia());
        ps.setString(9, p.getEstado());
        ps.setString(10, p.getResolucion());

        return ps.executeUpdate();
    }

    @Override
    public ArrayList<ProtocoloDec> findAll() throws Exception {
        String sql = "SELECT * FROM protocolo_dec";
        return ejecutarConsultaLista(sql);
    }

    @Override
    public ProtocoloDec get(int id) throws Exception {
        String sql = "SELECT * FROM protocolo_dec WHERE id_dec = ?";
        con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        rs = ps.executeQuery();
        
        if (rs.next()) {
            return mapear(rs);
        }
        return null;
    }

    @Override
    public ArrayList<ProtocoloDec> findByAlumno(int idAlumno) throws Exception {
        String sql = "SELECT * FROM protocolo_dec WHERE id_alumno = ?";
        con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps = con.prepareStatement(sql);
        ps.setInt(1, idAlumno);
        
        return procesarResultados(ps);
    }

    @Override
    public ArrayList<ProtocoloDec> findByEstado(String estado) throws Exception {
        String sql = "SELECT * FROM protocolo_dec WHERE estado = ?";
        con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps = con.prepareStatement(sql);
        ps.setString(1, estado); // Ej: "Abierto"
        
        return procesarResultados(ps);
    }

    @Override
    public int cerrarProtocolo(int idProtocolo, String resolucion) throws Exception {
        String sql = "UPDATE protocolo_dec SET estado = 'Cerrado', resolucion = ? WHERE id_dec = ?";
        
        con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps = con.prepareStatement(sql);
        
        ps.setString(1, resolucion);
        ps.setInt(2, idProtocolo);
        
        return ps.executeUpdate();
    }
    
    // --- MÉTODOS PRIVADOS DE AYUDA 
    
    private ArrayList<ProtocoloDec> ejecutarConsultaLista(String sql) throws Exception {
        con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps = con.prepareStatement(sql);
        return procesarResultados(ps);
    }

    private ArrayList<ProtocoloDec> procesarResultados(PreparedStatement ps) throws Exception {
        ArrayList<ProtocoloDec> list = new ArrayList<>();
        rs = ps.executeQuery();
        while (rs.next()) {
            list.add(mapear(rs));
        }
        return list;
    } 
    private ProtocoloDec mapear(ResultSet rs) throws Exception {
        ProtocoloDec p = new ProtocoloDec();
        p.setIdDec(rs.getInt("id_dec"));
        p.setIdAlumno(rs.getInt("id_alumno"));
        p.setIdFuncionario(rs.getInt("id_funcionario"));
        p.setIdCausa(rs.getInt("id_causa"));
        p.setFechaHora(rs.getTimestamp("fecha_hora"));
        p.setLugar(rs.getString("lugar"));
        p.setSububicacion(rs.getString("sububicacion"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setEvidencia(rs.getString("evidencia"));
        p.setEstado(rs.getString("estado"));
        p.setResolucion(rs.getString("resolucion"));
        return p;
    }

    @Override
    public int update(ProtocoloDec p) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int delete(int id) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}