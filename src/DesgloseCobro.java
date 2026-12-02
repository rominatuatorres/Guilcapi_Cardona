import java.math.BigDecimal;

public class DesgloseCobro {
    private final BigDecimal consulta;
    private final BigDecimal vacunas;
    private final BigDecimal total;
    private final int cantidadVacunas;

    public DesgloseCobro(BigDecimal consulta, BigDecimal vacunas, int cantidadVacunas) {
        this.consulta = consulta;
        this.vacunas = vacunas;
        this.total = consulta.add(vacunas);
        this.cantidadVacunas = cantidadVacunas;
    }

    public BigDecimal getConsulta() {
        return consulta;
    }

    public BigDecimal getVacunas() {
        return vacunas;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public int getCantidadVacunas() {
        return cantidadVacunas;
    }
}
