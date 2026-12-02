public class Perro extends Animal {
    private static final double TARIFA_CONSULTA = 25.00;
    private static final double PESO_PARA_RECARGO = 25.0;
    private static final double RECARGO_PERRO_GRANDE = 5.00;

    public Perro(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
    }

    @Override
    public String getEspecie() {
        return "Perro";
    }

    @Override
    public double getTarifaConsulta() {
        return TARIFA_CONSULTA;
    }

    @Override
    public double getRecargo() {
        return getPeso() > PESO_PARA_RECARGO ? RECARGO_PERRO_GRANDE : 0;
    }
}
