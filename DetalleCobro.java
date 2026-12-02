public class DetalleCobro {
    private final double valorConsulta;
    private final double valorVacunas;
    private final double total;

    public DetalleCobro(double valorConsulta, double valorVacunas) {
        this.valorConsulta = valorConsulta;
        this.valorVacunas = valorVacunas;
        this.total = valorConsulta + valorVacunas;
    }

    public double getValorConsulta() {
        return valorConsulta;
    }

    public double getValorVacunas() {
        return valorVacunas;
    }

    public double getTotal() {
        return total;
    }
}
