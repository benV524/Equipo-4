package dao;

import modelo.Persona;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import servicios.FactoriaServiciosImpl;

public class PersonaDAO implements iCrud{
    
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
        
    @Override
    public ArrayList<Persona> findAll() throws java.lang.ClassNotFoundException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.Exception {
        ArrayList<Persona>list=new ArrayList<>();
        String sql="select * from persona";
        con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps=con.prepareStatement(sql);
        rs=ps.executeQuery();
        while(rs.next()){
            Persona per=new Persona();
            per.setId(rs.getInt("Id"));
            per.setDni(rs.getString("DNI"));
            per.setNombre(rs.getString("Nombres"));
            list.add(per);
        }
        return list;
    }

    
    @Override
    public Persona get(int id) throws java.lang.ClassNotFoundException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.Exception{
        Persona p = null;
        String sql="select * from persona where Id="+id;
        con=FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps=con.prepareStatement(sql);
        rs=ps.executeQuery();
        if (rs.next())
        {
            p = new Persona();
            p.setId(rs.getInt("Id"));
            p.setDni(rs.getString("DNI"));
            p.setNombre(rs.getString("Nombres"));
        }
        return p;
    }

    
    @Override
    public int create(Persona per) throws java.lang.ClassNotFoundException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.Exception{
        String sql="insert into persona(DNI, Nombres)values('"+per.getDni()+"','"+per.getNombre()+"')";
        con=FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps=con.prepareStatement(sql);
        return ps.executeUpdate();
    }

    @Override
    public int update(Persona per) throws java.lang.ClassNotFoundException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.Exception {
        String sql="update persona set DNI='"+per.getDni()+"',Nombres='"+per.getNombre()+"'where Id="+per.getId();
        con=FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps=con.prepareStatement(sql);
        return ps.executeUpdate();
    }

    @Override
    public int delete(int id) throws java.lang.ClassNotFoundException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.Exception {
        String sql="delete from persona where Id="+id;
        con=FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
        ps=con.prepareStatement(sql);
        return ps.executeUpdate();
    }

 
    
}
