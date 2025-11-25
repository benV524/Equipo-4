package dao;

import dto.CausaDTO;
import java.util.ArrayList;

public interface iCrudCausa
{
    
    // 1. Listar todas (Para llenar el ComboBox)
    public ArrayList<CausaDTO> findAll() throws Exception;
    public CausaDTO get(int id) throws Exception;
    
    // 3. Crear nueva causa
    public int create(CausaDTO causa) throws Exception;
    
    // 4. Actualizar nombre de la causa
    public int update(CausaDTO causa) throws Exception;
    
    // 5. Borrar causa
    public int delete(int id) throws Exception;
}