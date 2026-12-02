import java.util.ArrayList;

public class Clinica {
    private final ArrayList<Animal> pacientes = new ArrayList<>();
    private final Agenda agenda = new Agenda();
    private int siguienteNumeroFicha = 1;

    public void cargarPacientesIniciales() {
        if (!pacientes.isEmpty()) {
            return;
        }
        registrarPaciente(new Perro(siguienteNumeroFicha++, "Firulais", 12, 30.0,
                "Andres Mora", "0991234567"));
        registrarPaciente(new Gato(siguienteNumeroFicha++, "Misha", 3, 4.5,
                "Carla Vega", "0987654321"));
        registrarPaciente(new Conejo(siguienteNumeroFicha++, "Tambor", 2, 1.8,
                "Carla Vega", "0987654321"));
        registrarPaciente(new Perro(siguienteNumeroFicha++, "Rocky", 4, 12.0,
                "Pedro Ruiz", "0975551234"));
    }

    public int siguienteNumeroFicha() {
        return siguienteNumeroFicha;
    }
    public void registrarPaciente(Animal paciente) {
        if (paciente == null || buscarPorFicha(paciente.getNumeroFicha()) != null) {
            throw new IllegalArgumentException("Paciente nulo o numero de ficha duplicado.");
        }
        pacientes.add(paciente);
        if (paciente.getNumeroFicha() >= siguienteNumeroFicha) {
            siguienteNumeroFicha = paciente.getNumeroFicha() + 1;
        }
    }
    public ArrayList<Animal> getPacientes() {
        return new ArrayList<>(pacientes);
    }
    public ArrayList<Animal> buscarPorDueno(String nombreDueno) {
        ArrayList<Animal> coincidencias = new ArrayList<>();
        for (Animal paciente : pacientes) {
            if (paciente.getNombreDueno().equalsIgnoreCase(nombreDueno.trim())) {
                coincidencias.add(paciente);
            }
        }
        return coincidencias;
    }
    public Animal buscarPorFicha(int numeroFicha) {
        for (Animal paciente : pacientes) {
            if (paciente.getNumeroFicha() == numeroFicha) {
                return paciente;
            }
        }
        return null;
    }
    public ArrayList<Integer> getTurnosDisponibles() {
        return agenda.getTurnosDisponibles();
    }
    public Atencion[] getAtenciones() {
        return agenda.getAtenciones();
    }
    public Atencion registrarAtencion(int indiceTurno, Animal paciente, int vacunas) {
        if (paciente == null || buscarPorFicha(paciente.getNumeroFicha()) == null
                || !agenda.estaDisponible(indiceTurno)) {
            return null;
        }
        Atencion atencion = new Atencion(indiceTurno, paciente, vacunas);
        return agenda.asignar(atencion) ? atencion : null;
    }
    public ResumenDiario getResumenDiario() {
        ResumenDiario resumen = new ResumenDiario();
        for (Atencion atencion : agenda.getAtenciones()) {
            if (atencion != null) {
                resumen.agregar(atencion);
            }
        }
        return resumen;
    }
}
