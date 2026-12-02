public abstract class Animal {
    private final String nombre;
    private final int edad;
    private final double peso;

    protected Animal(String nombre, int edad, double peso) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del animal es obligatorio.");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        if (peso <= 0 || Double.isNaN(peso) || Double.isInfinite(peso)) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
        this.nombre = nombre.trim();
        this.edad = edad;
        this.peso = peso;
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

    public abstract String getEspecie();

    public abstract double getTarifaConsulta();

    public double getRecargo() {
        return 0;
    }
}
