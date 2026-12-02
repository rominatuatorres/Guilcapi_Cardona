public class Gato extends Animal {
    public Gato(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
    }

    @Override
    public String getEspecie() {
        return "Gato";
    }

    @Override
    public double getTarifaConsulta() {
        return 20.00;
    }
}
