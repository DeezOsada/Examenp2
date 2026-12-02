public class Gato extends Animal {
    public Gato(int numeroFicha, String nombre, int edad, double peso,
                String nombreDueno, String telefonoDueno) {
        super(numeroFicha, nombre, edad, peso, nombreDueno, telefonoDueno);
    }

    @Override
    public String getEspecie() {
        return "Gato";
    }

    @Override
    public double getTarifaConsulta() {
        return 20.0;
    }
}
