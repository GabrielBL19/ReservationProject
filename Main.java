import java.util.Scanner;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {

        HashSet<Paciente> pacientes = new HashSet<>();
        HashSet<Sala> salas = new HashSet<>();
        HashSet<Usuario> usuarios = new HashSet<>();
        HashSet<Cita> citas = new HashSet<>();
        HashSet<Doctor> doctores = new HashSet<>();

        usuarios.add(new Usuario(1, "admin", "admin1234"));
        salas.add(new Sala(1, "Sala 1"));
        doctores.add(new Doctor(1, "Juan", "Ordoñez", "0301-1985-00164"));
        pacientes.add(new Paciente(1, "Pedro", "Suarez", "0301-2000-00187", "22/03/2000", "Barrio arriba", "9874-4569",
                true, "pedro@gmail.com"));
        citas.add(new Cita(1, "22/06/2024", "10:00"));

    }
}
