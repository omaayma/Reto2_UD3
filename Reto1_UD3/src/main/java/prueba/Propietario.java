package prueba;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
public class Propietario implements Serializable {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;

    private String nombre;
    private String apellido;
    private int edad;

    @OneToMany(mappedBy="propietario")
    Set<Mascota> mascotas = new HashSet<>();

    @ManyToMany
    Set<Veterinario> veterinarios = new HashSet<>();

    public Propietario() {}

    public Propietario(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    public void addMascota(Mascota m) {
        m.setPropietario(this);
        mascotas.add(m);
    }

    public void addVeterinario(Veterinario v) {
        veterinarios.add(v);
        v.getPropietarios().add(this);
    }

    public Set<Veterinario> getVeterinarios() {
        return veterinarios;
    }

    public long getId() { 
    	return id; }
    public String getNombre() { 
    	return nombre; }
    public void setNombre(String nombre) { 
    	this.nombre = nombre; }

    @Override
    public String toString() {
        return "Propietario [id=" + id + ", nombre=" + nombre + ", apellido=" + apellido +
                ", edad=" + edad + ", mascotas=" + mascotas + "]";
    }
}

