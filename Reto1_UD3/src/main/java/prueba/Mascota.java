package prueba;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Mascota implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    String nombre;

    @ManyToOne
    Propietario propietario;

    String especie;
    Genero genero;
    String nacimiento;

    @OneToMany(mappedBy = "mascota", cascade = CascadeType.ALL)
    List<CitaVeterinaria> citas = new ArrayList<>();

    public Mascota() {}

    public Mascota(String nombre, String especie, Genero genero, String nacimiento) {
        this.nombre = nombre;
        this.especie = especie;
        this.genero = genero;
        this.nacimiento = nacimiento;
    }

    public void addCita(CitaVeterinaria c) {
        c.setMascota(this);
        citas.add(c);
    }

    public void removeCita(CitaVeterinaria c) {
        citas.remove(c);
    }


    public long getId() { 
    	return id; }
    public void setId(long id) { 
    	this.id = id; }

    public String getNombre() { 
    	return nombre; }
    public void setNombre(String nombre) { 
    	this.nombre = nombre; }

    public Propietario getPropietario() { 
    	return propietario; }
    public void setPropietario(Propietario propietario) { 
    	this.propietario = propietario; }

    public String getEspecie() { 
    	return especie; }
    public void setEspecie(String especie) { 
    	this.especie = especie; }

    public Genero getGenero() { 
    	return genero; }
    public void setGenero(Genero genero) { 
    	this.genero = genero; }

    public String getNacimiento() { 
    	return nacimiento; }
    public void setNacimiento(String nacimiento) { 
    	this.nacimiento = nacimiento; }

    @Override
    public String toString() {
        return "Mascota [id=" + id + ", nombre=" + nombre + ", especie=" + especie +
               ", genero=" + genero + ", nacimiento=" + nacimiento + "]";
    }
}
