package prueba;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class CitaVeterinaria implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String fecha;
    private String motivo;

    @ManyToOne
    private Mascota mascota;

    public CitaVeterinaria() {}

    public CitaVeterinaria(String fecha, String motivo) {
        this.fecha = fecha;
        this.motivo = motivo;
    }

    public long getId() { 
    	return id; }

    public String getFecha() { 
    	return fecha; }
    public void setFecha(String fecha) { 
    	this.fecha = fecha; }

    public String getMotivo() { 
    	return motivo; }
    public void setMotivo(String motivo) { 
    	this.motivo = motivo; }

    public Mascota getMascota() { 
    	return mascota; }
    public void setMascota(Mascota mascota) { 
    	this.mascota = mascota; }

    @Override
    public String toString() {
        return "CitaVeterinaria [id=" + id + ", fecha=" + fecha + ", motivo=" + motivo + "]";
    }
}
