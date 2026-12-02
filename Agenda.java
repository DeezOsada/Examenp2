import java.util.ArrayList;
public class Agenda {
    public static final int CANTIDAD_TURNOS = 8;
    private static final int HORA_INICIAL = 9;
    private final Atencion[] turnos = new Atencion[CANTIDAD_TURNOS];

    public ArrayList<Integer> getTurnosDisponibles() {
        ArrayList<Integer> disponibles = new ArrayList<>();
        for (int i = 0; i < turnos.length; i++) {
            if (turnos[i] == null) {
                disponibles.add(i);
            }
        }
        return disponibles;
    }
    public boolean estaDisponible(int indiceTurno) {
        return indiceTurno >= 0 && indiceTurno < turnos.length && turnos[indiceTurno] == null;
    }
    public boolean asignar(Atencion atencion) {
        int indice = atencion.getIndiceTurno();
        if (!estaDisponible(indice)) {
            return false;
        }
        turnos[indice] = atencion;
        return true;
    }
    public Atencion[] getAtenciones() {
        return turnos.clone();
    }

    public static int indiceDelTurno(int hora) {
        if (hora < HORA_INICIAL || hora >= HORA_INICIAL + CANTIDAD_TURNOS) {
            return -1;
        }
        return hora - HORA_INICIAL;
    }
    public static String horaDelTurno(int indice) {
        if (indice < 0 || indice >= CANTIDAD_TURNOS) {
            throw new IllegalArgumentException("Turno no valido.");
        }
        return String.format("%02d:00", HORA_INICIAL + indice);
    }
}
