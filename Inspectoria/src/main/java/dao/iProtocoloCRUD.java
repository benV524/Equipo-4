package dao;

import java.util.ArrayList;
import modelo.ProtocoloDec;

public interface iProtocoloCRUD {

    public int create(ProtocoloDec p) throws Exception;
    public ArrayList<ProtocoloDec> findAll() throws Exception;
    public ProtocoloDec get(int id) throws Exception;
    public int update(ProtocoloDec p) throws Exception;
    public int delete(int id) throws Exception;
    /* metodos extras*/
    public ArrayList<ProtocoloDec> findByAlumno(int idAlumno) throws Exception;
    public ArrayList<ProtocoloDec> findByEstado(String estado) throws Exception;
    public int cerrarProtocolo(int idProtocolo, String resolucion) throws Exception;
}