package dto;

public class CausaDTO {

    private int idCausa;
    private String nombreCausa;

    // ===== CONSTRUCTORES =====

    public CausaDTO() {
    }

    public CausaDTO(int idCausa, String nombreCausa) {
        this.idCausa = idCausa;
        this.nombreCausa = nombreCausa;
    }

    // ===== GETTERS Y SETTERS =====

    public int getIdCausa() {
        return idCausa;
    }

    public void setIdCausa(int idCausa) {
        this.idCausa = idCausa;
    }

    public String getNombreCausa() {
        return nombreCausa;
    }

    public void setNombreCausa(String nombreCausa) {
        this.nombreCausa = nombreCausa;
    }

    // ===== TO_STRING =====

    @Override
    public String toString() {
        return "CausaDTO{" +
                "idCausa=" + idCausa +
                ", nombreCausa='" + nombreCausa + '\'' +
                '}';
    }
}
