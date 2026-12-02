public class Conejo extends Animal {
    public Conejo(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
    }

    @Override
    public String getEspecie() {
        return "Conejo";
    }

    @Override
    public double getTarifaConsulta() {
        return 18.00;
    }
}
