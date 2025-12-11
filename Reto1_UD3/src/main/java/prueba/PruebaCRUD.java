package prueba;

import java.util.List;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class PruebaCRUD {

    static EntityManagerFactory emf = Persistence.createEntityManagerFactory("MascotasPropietarios");
    static EntityManager em = emf.createEntityManager();
    static EntityTransaction transaction = em.getTransaction();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opc = 0;

        try {
            while (opc != 21) { 
                System.out.println("\n Menú ");
                System.out.println("1. Añadir propietario");
                System.out.println("2. Mostrar propietarios");
                System.out.println("3. Actualizar nombre propietario");
                System.out.println("4. Eliminar propietario");
                System.out.println("5. Añadir mascota a propietario");
                System.out.println("6. Añadir cita a mascota");
                System.out.println("7. Mostrar citas de mascota");
                System.out.println("8. Actualizar motivo de cita");
                System.out.println("9. Eliminar cita");
                System.out.println("10. Asignar veterinario a propietario");
                System.out.println("11. Mostrar veterinarios de propietario");
                System.out.println("12. Salir");
                System.out.println("13. Listar nombres y apellidos de propietarios");
                System.out.println("14. Listar propietarios mayores de 25 años");
                System.out.println("15. Listar mascotas ordenadas por nombre");
                System.out.println("16. Buscar propietario exacto y mascotas aproximadas");
                System.out.println("17. Listar propietarios con edad entre 20 y 40");
                System.out.println("18. Estadísticas: total de mascotas y edad media propietarios");
                System.out.println("19. Listar mascotas y sus propietarios (JOIN)");
                System.out.println("20. Listar propietarios y sus veterinarios (JOIN)");
                System.out.println("21. Salir del programa");
                System.out.print("Elige: ");

                while (!sc.hasNextInt()) sc.next();
                opc = sc.nextInt();
                sc.nextLine();

                switch (opc) {
                    case 1: addPropietario(); break;
                    case 2: mostrarPropietarios(); break;
                    case 3: actualizarNombre(); break;
                    case 4: eliminarPropietario(); break;
                    case 5: añadirMascotaAPropietario(); break;
                    case 6: addCita(); break;
                    case 7: mostrarCitas(); break;
                    case 8: actualizarCita(); break;
                    case 9: eliminarCita(); break;
                    case 10: asignarVeterinarioAPropietario(); break;
                    case 11: mostrarVeterinariosDePropietario(); break;
                    case 12: System.out.println("Saliendo..."); return;
                    case 13: listarNombresApellidosPropietarios(); break;
                    case 14: listarPropietariosMayoresDe25(); break;
                    case 15: listarMascotasOrdenadasPorNombre(); break;
                    case 16: buscarPropietarioExactoYAproximado(); break;
                    case 17: listarPropietariosEdadEntre20y40(); break;
                    case 18: estadisticasMascotasPropietarios(); break;
                    case 19: listarMascotasYPropietarios(); break;
                    case 20: listarPropietariosYVeterinarios(); break;
                    case 21: System.out.println("Saliendo..."); break;
                    default: System.out.println("Opción inválida");
                }
            }
        } finally {
            sc.close();
            em.close();
            emf.close();
        }
    }

    public static void addPropietario() {
        System.out.print("Nombre: "); 
        String nombre = sc.nextLine();
        System.out.print("Apellido: "); 
        String apellido = sc.nextLine();
        System.out.print("Edad: "); 
        int edad = sc.nextInt(); 
        sc.nextLine();

        Propietario p = new Propietario(nombre, apellido, edad);

        transaction.begin();
        em.persist(p);
        transaction.commit();

        System.out.println("Propietario añadido.");
    }

    public static void mostrarPropietarios() {
        List<Propietario> lista = em.createQuery("SELECT p FROM Propietario p", Propietario.class).getResultList();
        for (Propietario p : lista) 
            System.out.println(p);
    }

    public static void actualizarNombre() {
        System.out.print("ID propietario: "); long id = sc.nextLong(); sc.nextLine();
        Propietario p = em.find(Propietario.class, id);
        if (p == null) { System.out.println("No encontrado."); return; }

        System.out.print("Nuevo nombre: "); String nombre = sc.nextLine();
        transaction.begin();
        p.setNombre(nombre);
        em.merge(p);
        transaction.commit();
        System.out.println("Nombre actualizado.");
    }

    public static void eliminarPropietario() {
        System.out.print("ID propietario: "); long id = sc.nextLong(); sc.nextLine();
        Propietario p = em.find(Propietario.class, id);
        if (p == null) { System.out.println("No existe."); return; }

        transaction.begin();
        em.remove(p);
        transaction.commit();
        System.out.println("Propietario eliminado.");
    }

    public static void añadirMascotaAPropietario() {
        System.out.print("ID propietario: "); long id = sc.nextLong(); sc.nextLine();
        Propietario p = em.find(Propietario.class, id);
        if (p == null) { System.out.println("No existe propietario."); return; }

        System.out.print("Nombre mascota: "); 
        String nombre = sc.nextLine();
        System.out.print("Especie: "); 
        String especie = sc.nextLine();
        System.out.print("Nacimiento yyyy-mm-dd: "); 
        String fecha = sc.nextLine();
        System.out.print("Género (F/M): "); 
        String g = sc.nextLine();
        Genero genero = g.equalsIgnoreCase("F") ? Genero.F : Genero.M;

        Mascota m = new Mascota(nombre, especie, genero, fecha);
        p.addMascota(m);

        transaction.begin();
        em.merge(p);
        transaction.commit();

        System.out.println("Mascota añadida al propietario.");
    }

    public static void addCita() {
        System.out.print("ID de la mascota: "); long id = sc.nextLong(); sc.nextLine();
        Mascota m = em.find(Mascota.class, id);
        if (m == null) { System.out.println("Mascota no encontrada."); return; }

        System.out.print("Fecha: "); 
        String fecha = sc.nextLine();
        System.out.print("Motivo: "); 
        String motivo = sc.nextLine();

        CitaVeterinaria c = new CitaVeterinaria(fecha, motivo);
        m.addCita(c);

        transaction.begin();
        em.persist(c);
        transaction.commit();
        System.out.println("Cita añadida.");
    }

    public static void mostrarCitas() {
        System.out.print("ID mascota: "); long id = sc.nextLong(); sc.nextLine();
        Mascota m = em.find(Mascota.class, id);
        if (m == null) { System.out.println("Mascota no encontrada."); return; }

        System.out.println("Citas:");
        for (CitaVeterinaria c : m.citas) 
            System.out.println(c);
    }

    public static void actualizarCita() {
        System.out.print("ID cita: "); long id = sc.nextLong(); sc.nextLine();
        CitaVeterinaria c = em.find(CitaVeterinaria.class, id);
        if (c == null) { System.out.println("Cita no encontrada."); return; }

        System.out.print("Nuevo motivo: "); 
        String motivo = sc.nextLine();
        transaction.begin();
        c.setMotivo(motivo);
        em.merge(c);
        transaction.commit();
        System.out.println("Cita actualizada.");
    }

    public static void eliminarCita() {
        System.out.print("ID cita: "); long id = sc.nextLong(); sc.nextLine();
        CitaVeterinaria c = em.find(CitaVeterinaria.class, id);
        if (c == null) { System.out.println("Cita no encontrada."); return; }

        transaction.begin();
        em.remove(c);
        transaction.commit();
        System.out.println("Cita eliminada.");
    }

    public static void asignarVeterinarioAPropietario() {
        System.out.print("ID propietario: "); long id = sc.nextLong(); sc.nextLine();
        Propietario p = em.find(Propietario.class, id);
        if (p == null) { System.out.println("No existe propietario."); return; }

        System.out.print("Nombre veterinario: "); 
        String nombre = sc.nextLine();
        System.out.print("Especialidad: "); 
        String esp = sc.nextLine();

        Veterinario v = new Veterinario(nombre, esp);

        transaction.begin();
        em.persist(v);
        p.addVeterinario(v);
        em.merge(p);
        transaction.commit();
        System.out.println("Veterinario asignado correctamente.");
    }

    public static void mostrarVeterinariosDePropietario() {
        System.out.print("ID propietario: "); long id = sc.nextLong(); sc.nextLine();
        Propietario p = em.find(Propietario.class, id);
        if (p == null) { System.out.println("No existe propietario."); return; }

        if (p.veterinarios.isEmpty()) { System.out.println("No tiene veterinarios asignados."); return; }

        System.out.println("Veterinarios de " + p.getNombre() + ":");
        for (Veterinario v : p.veterinarios) 
            System.out.println(v);
    }
    
    /*Desde aquí añado lo nuevo a este reto, que son las siguientes consultas JPQL:*/

    // 1. Listado de todas las entidades de una tabla seleccionando solo algunos campos:
    public static void listarNombresApellidosPropietarios() {
        List<Object[]> nombresApellidos = em.createQuery(
            "SELECT p.nombre, p.apellido FROM Propietario p", Object[].class)
            .getResultList();

        System.out.println("Listado de nombres y apellidos de todos los propietarios:");
        for (Object[] row : nombresApellidos) {
            System.out.println("Nombre: " + row[0] + ", Apellido: " + row[1]);
        }
    }

    // 2.Listado filtrado por algún criterio (WHERE:
    public static void listarPropietariosMayoresDe25() {
        List<Propietario> mayores25 = em.createQuery(
            "SELECT p FROM Propietario p WHERE p.edad > :edad", Propietario.class)
            .setParameter("edad", 25)
            .getResultList();

        System.out.println("Propietarios mayores de 25 años:");
        mayores25.forEach(System.out::println);
    }

    // 3. Listados ordenados por algún criterio:
    public static void listarMascotasOrdenadasPorNombre() {
        List<Mascota> mascotasOrdenadas = em.createQuery(
            "SELECT m FROM Mascota m ORDER BY m.nombre ASC", Mascota.class)
            .getResultList();

        System.out.println("Mascotas ordenadas por nombre:");
        mascotasOrdenadas.forEach(System.out::println);
    }

    // 4.Búsqueda de elementos por criterios exactos y aproximados:
    public static void buscarPropietarioExactoYAproximado() {
        try {
            Propietario exacto = em.createQuery(
                "SELECT p FROM Propietario p WHERE p.nombre = :nombre", Propietario.class)
                .setParameter("nombre", "Omayma")
                .getSingleResult();
            System.out.println("Propietario exacto: " + exacto);
        } catch (Exception e) {
            System.out.println("No se encontró el propietario exacto.");
        }

        List<Mascota> aproximado = em.createQuery(
            "SELECT m FROM Mascota m WHERE m.nombre LIKE :nombre", Mascota.class)
            .setParameter("nombre", "%Max%") /*CUALQUIER COSA QUE CONTENGA MAX*/
            .getResultList();
        System.out.println("Mascotas cuyo nombre contiene 'Max':");
        aproximado.forEach(System.out::println);
    }

    // 5.Listado de elementos que cumplen que un determinado campo numérico esté en un rango determinado:
    public static void listarPropietariosEdadEntre20y40() {
        List<Propietario> rangoEdad = em.createQuery(
            "SELECT p FROM Propietario p WHERE p.edad BETWEEN :min AND :max", Propietario.class)
            .setParameter("min", 20)
            .setParameter("max", 40)
            .getResultList();

        System.out.println("Propietarios con edad entre 20 y 40:");
        rangoEdad.forEach(System.out::println);
    }

    // 6.Obtención de sumas, medias, número de registros que cumplen un criterio:
    public static void estadisticasMascotasPropietarios() {
        Long totalMascotas = em.createQuery(
            "SELECT COUNT(m) FROM Mascota m", Long.class)
            .getSingleResult();
        System.out.println("Total de mascotas: " + totalMascotas);

        Double mediaEdad = em.createQuery(
            "SELECT AVG(p.edad) FROM Propietario p", Double.class)
            .getSingleResult();
        System.out.println("Edad media de propietarios: " + mediaEdad);
    }

    // 7.Algún join:
    public static void listarMascotasYPropietarios() {
        List<Object[]> joinMascotaPropietario = em.createQuery(
            "SELECT m.nombre, p.nombre FROM Mascota m JOIN m.propietario p", Object[].class)
            .getResultList();

        System.out.println("Mascotas y sus propietarios:");
        for (Object[] row : joinMascotaPropietario) {
            System.out.println("Mascota: " + row[0] + ", Propietario: " + row[1]);
        }
    }

    public static void listarPropietariosYVeterinarios() {
        List<Object[]> joinPropietarioVet = em.createQuery(
            "SELECT p.nombre, v.nombre FROM Propietario p JOIN p.veterinarios v", Object[].class)
            .getResultList();

        System.out.println("Propietarios y sus veterinarios:");
        for (Object[] row : joinPropietarioVet) {
            System.out.println("Propietario: " + row[0] + ", Veterinario: " + row[1]);
        }
    }
}


