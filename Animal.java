public abstract class Animal {
    private final int numeroFicha;
    private final String nombre;
    private final int edad;
    private final double peso;
    private final String nombreDueno;
    private final String telefonoDueno;

    protected Animal(int numeroFicha, String nombre, int edad, double peso,
                     String nombreDueno, String telefonoDueno) {
        if (numeroFicha < 1 || nombre == null || nombre.trim().isEmpty()
                || edad < 0 || !Double.isFinite(peso) || peso <= 0
                || nombreDueno == null || nombreDueno.trim().isEmpty()
                || telefonoDueno == null || telefonoDueno.trim().isEmpty()) {
            throw new IllegalArgumentException("Datos de paciente no validos.");
        }
        this.numeroFicha = numeroFicha;
        this.nombre = nombre.trim();
        this.edad = edad;
        this.peso = peso;
        this.nombreDueno = nombreDueno.trim();
        this.telefonoDueno = telefonoDueno.trim();
    }
    public int getNumeroFicha() {
        return numeroFicha;
    }
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }
    public double getPeso() {
        return peso;
    }
    public String getNombreDueno() {
        return nombreDueno;
    }
    public String getTelefonoDueno() {
        return telefonoDueno;
    }
    public abstract String getEspecie();
    public abstract double getTarifaConsulta();
    public double getRecargoConsulta() {
        return 0.0;
    }

    @Override
    public String toString() {
        return String.format("Ficha %d | %s | %s | %d anos | %.2f kg | Dueno: %s | Tel: %s",
                numeroFicha, nombre, getEspecie(), edad, peso, nombreDueno, telefonoDueno);
    }
}
