package dao;

import java.util.ArrayList;
import modelo.Alumno;

public interface iCrudAlumno {

    public int create(Alumno a) throws Exception;
    public ArrayList<Alumno> findAll() throws Exception;
    public Alumno get(int id) throws Exception;
    public int update(Alumno a) throws Exception;
    public int delete(int id) throws Exception;
}