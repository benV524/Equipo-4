package dao;

import java.util.ArrayList;
import modelo.ProtocoloDec;

public interface iProtocoloCrud {
    public int create(ProtocoloDec p) throws Exception;
    public ProtocoloDec get(int id) throws Exception;
    public ArrayList<ProtocoloDec> findAll() throws Exception;
    public ArrayList<ProtocoloDec> findByAlumno(int idAlumno) throws Exception;
    public ArrayList<ProtocoloDec> findByEstado(String estado) throws Exception;
    public int cerrarProtocolo(int idProtocolo, String resolucion) throws Exception;
}