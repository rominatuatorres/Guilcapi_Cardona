public class Paciente {
    private static int siguienteNumeroFicha = 1;

    private final int numeroFicha;
    private final Animal animal;
    private final String nombreDueno;
    private final String telefonoDueno;

    public Paciente(Animal animal, String nombreDueno, String telefonoDueno) {
        if (animal == null) {
            throw new IllegalArgumentException("Debe seleccionar un animal válido.");
        }
        if (nombreDueno == null || nombreDueno.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del dueño es obligatorio.");
        }
        if (telefonoDueno == null || telefonoDueno.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono del dueño es obligatorio.");
        }
        this.numeroFicha = siguienteNumeroFicha++;
        this.animal = animal;
        this.nombreDueno = nombreDueno.trim();
        this.telefonoDueno = telefonoDueno.trim();
    }

    public int getNumeroFicha() {
        return numeroFicha;
    }

    public Animal getAnimal() {
        return animal;
    }

    public String getNombreDueno() {
        return nombreDueno;
    }

    public String getTelefonoDueno() {
        return telefonoDueno;
    }

    @Override
    public String toString() {
        return "Ficha " + numeroFicha + " - " + animal.getNombre() + " (" + animal.getEspecie()
                + "), " + nombreDueno;
    }
}
