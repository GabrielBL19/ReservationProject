import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;

public class Main {

    public static boolean login(String usuario, String contrasenia, List<Usuario> usuarios) {
        for (Usuario u : usuarios) {
            if (u.getUsuario().equals(usuario) && u.getPassword().equals(contrasenia)) {
                return true;
            }
        }
        return false;
    }

    public static void mostrarMenu() {
        Scanner scanner = new Scanner(System.in);

        int opcion = 0;
        while (opcion != 6) {
            System.out.println("========== MENU ==========");
            System.out.println("Seleccione una opción:");
            System.out.println("1. Pacientes");
            System.out.println("2. Citas");
            System.out.println("3. Doctores");
            System.out.println("4. Salas");
            System.out.println("5. Usuarios");
            System.out.println("6. Salir");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Opción Pacientes seleccionada.");
                    break;
                case 2:
                    System.out.println("Opción Citas seleccionada.");
                    break;
                case 3:
                    System.out.println("Opción Doctores seleccionada.");
                    break;
                case 4:
                    System.out.println("Opción Salas seleccionada.");
                    break;
                case 5:
                    System.out.println("Opción Usuarios seleccionada.");
                    break;
                case 6:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        }

    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Paciente> pacientes = new ArrayList<>();
        List<Sala> salas = new ArrayList<>();
        List<Usuario> usuarios = new ArrayList<>();
        List<Cita> citas = new ArrayList<>();
        List<Doctor> doctores = new ArrayList<>();

        usuarios.add(new Usuario(1, "admin", "admin1234"));
        salas.add(new Sala(1, "Sala 1"));
        doctores.add(new Doctor(1, "Juan", "Ordoñez", "0301-1985-00164"));
        pacientes.add(new Paciente(1, "Pedro", "Suarez", "0301-2000-00187", "22/03/2000", "Barrio arriba", "9874-4569",
                true, "pedro@gmail.com"));
        citas.add(new Cita(1, "22/06/2024", "10:00"));

        String user = "";
        String contrasenia = "";
        System.out.println("========== LOGIN ==========");
        System.out.print("Ingrese su nombre de usuario: ");
        user = scanner.nextLine();
        System.out.print("Ingrese su contraseña: ");
        contrasenia = scanner.nextLine();

        boolean logueado = login(user, contrasenia, usuarios);

        if (logueado) {
            System.out.println("¡Bienvenido al sistema! + usuario: " + user);
            mostrarMenu();
        } else {
            System.out.println("Nombre de usuario o contraseña incorrectos.");
        }

        scanner.close();

    }
}
