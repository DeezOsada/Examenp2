public class Conejo extends Animal {
    public Conejo(int numeroFicha, String nombre, int edad, double peso,
                  String nombreDueno, String telefonoDueno) {
        super(numeroFicha, nombre, edad, peso, nombreDueno, telefonoDueno);
    }

    @Override
    public String getEspecie() {
        return "Conejo";
    }

    @Override
    public double getTarifaConsulta() {
        return 18.0;
    }
}
