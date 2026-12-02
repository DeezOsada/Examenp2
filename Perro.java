public class Perro extends Animal {
    public Perro(int numeroFicha, String nombre, int edad, double peso,
                 String nombreDueno, String telefonoDueno) {
        super(numeroFicha, nombre, edad, peso, nombreDueno, telefonoDueno);
    }

    @Override
    public String getEspecie() {
        return "Perro";
    }

    @Override
    public double getTarifaConsulta() {
        return 25.0;
    }

    @Override
    public double getRecargoConsulta() {
        return getPeso() > 25.0 ? 5.0 : 0.0;
    }
}
