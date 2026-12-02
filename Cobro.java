public class Cobro {
    private static final double PRECIO_VACUNA = 12.0;
    private static final double DESCUENTO_MAYOR = 0.15;

    public static DetalleCobro calcular(Animal paciente) {
        return calcular(paciente, 0);
    }

    public static DetalleCobro calcular(Animal paciente, int cantidadVacunas) {
        if (paciente == null || cantidadVacunas < 0 || cantidadVacunas > 3) {
            throw new IllegalArgumentException("Paciente o cantidad de vacunas no validos.");
        }

        double consulta = paciente.getTarifaConsulta() + paciente.getRecargoConsulta();
        if (paciente.getEdad() >= 10) {
            consulta *= 1.0 - DESCUENTO_MAYOR;
        }
        double vacunas = cantidadVacunas * PRECIO_VACUNA;
        return new DetalleCobro(consulta, vacunas);
    }
}
