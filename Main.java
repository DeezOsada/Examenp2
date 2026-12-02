import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Main {
    private static final Scanner ENTRADA = new Scanner(System.in);
    private static final Clinica CLINICA = new Clinica();

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        CLINICA.cargarPacientesIniciales();

        if (args.length > 0 && "--consola".equals(args[0])) {
            iniciarConsola();
        } else {
            SwingUtilities.invokeLater(() -> new VentanaClinica(CLINICA).setVisible(true));
        }
    }

    private static void iniciarConsola() {
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("Opcion: ");
            switch (opcion) {
                case 1:
                    registrarPaciente();
                    break;
                case 2:
                    listarPacientes(CLINICA.getPacientes());
                    break;
                case 3:
                    buscarPorDueno();
                    break;
                case 4:
                    mostrarTurnosDisponibles();
                    break;
                case 5:
                    atenderPaciente();
                    break;
                case 6:
                    mostrarResumenDelDia();
                    break;
                case 7:
                    salir = true;
                    System.out.println("Programa cerrado. Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion no valida. Elija un numero del 1 al 7.");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Clinica Veterinaria San Roque ===");
        System.out.println("1. Registrar paciente");
        System.out.println("2. Listar todos los pacientes");
        System.out.println("3. Buscar mascotas por nombre del dueno");
        System.out.println("4. Ver turnos disponibles");
        System.out.println("5. Asignar turno, atender y cobrar");
        System.out.println("6. Resumen del dia");
        System.out.println("7. Salir");
    }

    private static void registrarPaciente() {
        System.out.println("\n--- Registro de paciente ---");
        String nombre = leerTexto("Nombre del animal: ");
        int especie = leerOpcionEspecie();
        int edad = leerEnteroNoNegativo("Edad en anos: ");
        double peso = leerPeso();
        String dueno = leerTexto("Nombre del dueno: ");
        String telefono = leerTexto("Telefono: ");

        Animal paciente;
        int numeroFicha = CLINICA.siguienteNumeroFicha();
        switch (especie) {
            case 1:
                paciente = new Perro(numeroFicha, nombre, edad, peso, dueno, telefono);
                break;
            case 2:
                paciente = new Gato(numeroFicha, nombre, edad, peso, dueno, telefono);
                break;
            default:
                paciente = new Conejo(numeroFicha, nombre, edad, peso, dueno, telefono);
        }
        CLINICA.registrarPaciente(paciente);
        System.out.println("Paciente registrado con ficha " + paciente.getNumeroFicha() + ".");
    }

    private static int leerOpcionEspecie() {
        while (true) {
            System.out.println("Especie: 1. Perro  2. Gato  3. Conejo");
            int opcion = leerEntero("Seleccione especie: ");
            if (opcion >= 1 && opcion <= 3) {
                return opcion;
            }
            System.out.println("Opcion no valida. Solo se registran perros, gatos y conejos.");
        }
    }

    private static void buscarPorDueno() {
        String nombre = leerTexto("Nombre del dueno: ");
        ArrayList<Animal> mascotas = CLINICA.buscarPorDueno(nombre);
        if (mascotas.isEmpty()) {
            System.out.println("No se encontraron pacientes para ese dueno.");
        } else {
            listarPacientes(mascotas);
        }
    }

    private static void listarPacientes(ArrayList<Animal> pacientes) {
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
            return;
        }
        System.out.println("\n--- Pacientes ---");
        for (Animal paciente : pacientes) {
            System.out.println(paciente);
        }
    }

    private static void mostrarTurnosDisponibles() {
        ArrayList<Integer> disponibles = CLINICA.getTurnosDisponibles();
        if (disponibles.isEmpty()) {
            System.out.println("No quedan turnos disponibles.");
            return;
        }
        System.out.println("Turnos disponibles:");
        for (int turno : disponibles) {
            System.out.println(" - " + Agenda.horaDelTurno(turno));
        }
    }

    private static void atenderPaciente() {
        ArrayList<Integer> disponibles = CLINICA.getTurnosDisponibles();
        if (disponibles.isEmpty()) {
            System.out.println("No quedan turnos disponibles.");
            return;
        }
        mostrarTurnosDisponibles();
        int hora = leerEntero("Ingrese la hora del turno (9 a 16): ");
        int turno = Agenda.indiceDelTurno(hora);
        if (turno < 0 || !disponibles.contains(turno)) {
            System.out.println("Ese turno no esta disponible.");
            return;
        }

        int ficha = leerEntero("Numero de ficha del paciente: ");
        Animal paciente = CLINICA.buscarPorFicha(ficha);
        if (paciente == null) {
            System.out.println("No existe un paciente con esa ficha. La agenda no cambio.");
            return;
        }

        int vacunas = leerVacunas();
        Atencion atencion = CLINICA.registrarAtencion(turno, paciente, vacunas);
        if (atencion == null) {
            System.out.println("No se pudo asignar el turno porque ya no esta disponible.");
            return;
        }

        DetalleCobro cobro = atencion.getCobro();
        System.out.println("\nAtencion registrada para " + paciente.getNombre()
                + " a las " + Agenda.horaDelTurno(turno) + ".");
        System.out.printf("Consulta: $%.2f%n", cobro.getValorConsulta());
        System.out.printf("Vacunas (%d): $%.2f%n", vacunas, cobro.getValorVacunas());
        System.out.printf("Total: $%.2f%n", cobro.getTotal());
    }

    private static int leerVacunas() {
        while (true) {
            int vacunas = leerEntero("Cantidad de vacunas (0 a 3): ");
            if (vacunas >= 0 && vacunas <= 3) {
                return vacunas;
            }
            System.out.println("La cantidad de vacunas debe estar entre 0 y 3.");
        }
    }

    private static void mostrarResumenDelDia() {
        ResumenDiario resumen = CLINICA.getResumenDiario();
        System.out.println("\n--- Resumen del dia ---");
        System.out.printf("Recaudacion total: $%.2f%n", resumen.getRecaudacionTotal());
        System.out.println("Atenciones realizadas: " + resumen.getTotalAtenciones());
        System.out.println("Perros atendidos: " + resumen.getPerros());
        System.out.println("Gatos atendidos: " + resumen.getGatos());
        System.out.println("Conejos atendidos: " + resumen.getConejos());
        System.out.println("Vacunas aplicadas: " + resumen.getVacunasAplicadas());
    }

    private static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = ENTRADA.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El dato no puede quedar vacio.");
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = ENTRADA.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private static int leerEnteroNoNegativo(String mensaje) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor >= 0) {
                return valor;
            }
            System.out.println("La edad no puede ser negativa.");
        }
    }

    private static double leerPeso() {
        while (true) {
            System.out.print("Peso en kilos: ");
            String texto = ENTRADA.nextLine().trim().replace(',', '.');
            try {
                double peso = Double.parseDouble(texto);
                if (Double.isFinite(peso) && peso > 0) {
                    return peso;
                }
            } catch (NumberFormatException e) {
                System.out.println("El peso debe ser un numero mayor que cero.");
                continue;
            }
            System.out.println("El peso debe ser un numero mayor que cero.");
        }
    }
}
