public class Atencion {
    private final int indiceTurno;
    private final Animal paciente;
    private final int vacunasAplicadas;
    private final DetalleCobro cobro;

    public Atencion(int indiceTurno, Animal paciente, int vacunasAplicadas) {
        if (indiceTurno < 0 || indiceTurno >= Agenda.CANTIDAD_TURNOS
                || paciente == null || vacunasAplicadas < 0 || vacunasAplicadas > 3) {
            throw new IllegalArgumentException("Datos de atencion no validos.");
        }
        this.indiceTurno = indiceTurno;
        this.paciente = paciente;
        this.vacunasAplicadas = vacunasAplicadas;
        this.cobro = vacunasAplicadas == 0
                ? Cobro.calcular(paciente)
                : Cobro.calcular(paciente, vacunasAplicadas);
    }

    public int getIndiceTurno() {
        return indiceTurno;
    }
    public Animal getPaciente() {
        return paciente;
    }
    public int getVacunasAplicadas() {
        return vacunasAplicadas;
    }
    public DetalleCobro getCobro() {
        return cobro;
    }
}
