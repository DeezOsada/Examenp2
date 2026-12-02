public class ResumenDiario {
    private double recaudacionTotal;
    private int totalAtenciones;
    private int perros;
    private int gatos;
    private int conejos;
    private int vacunasAplicadas;

    public void agregar(Atencion atencion) {
        recaudacionTotal += atencion.getCobro().getTotal();
        totalAtenciones++;
        vacunasAplicadas += atencion.getVacunasAplicadas();

        String especie = atencion.getPaciente().getEspecie();
        if ("Perro".equals(especie)) {
            perros++;
        } else if ("Gato".equals(especie)) {
            gatos++;
        } else if ("Conejo".equals(especie)) {
            conejos++;
        }
    }

    public double getRecaudacionTotal() {
        return recaudacionTotal;
    }

    public int getTotalAtenciones() {
        return totalAtenciones;
    }

    public int getPerros() {
        return perros;
    }

    public int getGatos() {
        return gatos;
    }

    public int getConejos() {
        return conejos;
    }

    public int getVacunasAplicadas() {
        return vacunasAplicadas;
    }
}
