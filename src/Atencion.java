import java.math.BigDecimal;

public class Atencion {
    private static final BigDecimal PRECIO_VACUNA = new BigDecimal("12.00");
    private static final BigDecimal TASA_DESCUENTO = new BigDecimal("0.15");

    public DesgloseCobro calcularCobro(Paciente paciente) {
        return calcularCobro(paciente, 0);
    }

    public DesgloseCobro calcularCobro(Paciente paciente, int cantidadVacunas) {
        if (paciente == null) {
            throw new IllegalArgumentException("Debe seleccionar un paciente.");
        }
        if (cantidadVacunas < 0 || cantidadVacunas > 3) {
            throw new IllegalArgumentException("La cantidad de vacunas debe estar entre cero y tres.");
        }

        Animal animal = paciente.getAnimal();
        BigDecimal consulta = BigDecimal.valueOf(animal.getTarifaConsulta() + animal.getRecargo());
        if (animal.getEdad() >= 10) {
            consulta = consulta.multiply(BigDecimal.ONE.subtract(TASA_DESCUENTO));
        }

        BigDecimal vacunas = PRECIO_VACUNA.multiply(BigDecimal.valueOf(cantidadVacunas));
        return new DesgloseCobro(consulta, vacunas, cantidadVacunas);
    }
}
