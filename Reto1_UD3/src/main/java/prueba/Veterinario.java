package prueba;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Veterinario implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nombre;
    private String especialidad;

    @ManyToMany(mappedBy = "veterinarios")
    Set<Propietario> propietarios = new HashSet<>();

    public Veterinario() {}

    public Veterinario(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public Set<Propietario> getPropietarios() { return propietarios; }

    @Override
    public String toString() {
        return "Veterinario [id=" + id + ", nombre=" + nombre + ", especialidad=" + especialidad + "]";
    }
}
