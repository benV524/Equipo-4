package dao;

import dto.CausaDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import servicios.FactoriaServiciosImpl;

public class CausaDAO implements iCrudCausa{

    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;

    @Override
    public ArrayList<CausaDTO> findAll() throws Exception {
        ArrayList<CausaDTO> lista = new ArrayList<>();
        String sql = "SELECT id_causa, nombre_causa FROM causa";

        con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        try{
        ps = con.prepareStatement(sql);
        rs = ps.executeQuery();

        while (rs.next()) {
            CausaDTO dto = new CausaDTO();

            dto.setIdCausa(rs.getInt("id_causa"));
            dto.setNombreCausa(rs.getString("nombre_causa"));
            lista.add(dto);
        }} catch (Exception e){throw e;
        } finally{
            if (rs!=null)rs.close();
            if (ps!=null)ps.close();
        }
        return lista;
    }
    @Override
    public CausaDTO get(int id) throws Exception {
        CausaDTO dto = null;
        String sql = "SELECT id_causa, nombre_causa FROM causa WHERE id_causa = ?";

        con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        rs = ps.executeQuery();

        if (rs.next()) {
            dto = new CausaDTO();
            dto.setIdCausa(rs.getInt("id_causa"));
            dto.setNombreCausa(rs.getString("nombre_causa"));
        }
        return dto;
    }

    // 3. CREAR (Insertar nueva causa)
    @Override
    public int create(CausaDTO dto) throws Exception {
        // No insertamos el ID porque es AUTO_INCREMENT en la base de datos
        String sql = "INSERT INTO causa (nombre_causa) VALUES (?)";

        con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps = con.prepareStatement(sql);
        
        ps.setString(1, dto.getNombreCausa());

        return ps.executeUpdate();
    }

    // 4. ACTUALIZAR
    @Override
    public int update(CausaDTO dto) throws Exception {
        String sql = "UPDATE causa SET nombre_causa = ? WHERE id_causa = ?";

        con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps = con.prepareStatement(sql);

        ps.setString(1, dto.getNombreCausa());
        ps.setInt(2, dto.getIdCausa());

        return ps.executeUpdate();
    }

    // 5. ELIMINAR
    @Override
    public int delete(int id) throws Exception {
        String sql = "DELETE FROM causa WHERE id_causa = ?";

        con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        try{
        ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        return ps.executeUpdate();
        }finally{
        if(ps!=null)ps.close();
        }
        
    }
}