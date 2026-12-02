import java.math.BigDecimal;

public class ReporteDiario {
    private final BigDecimal totalRecaudado;
    private final int cantidadAtenciones;
    private final int perros;
    private final int gatos;
    private final int conejos;
    private final int vacunas;

    public ReporteDiario(BigDecimal totalRecaudado, int cantidadAtenciones, int perros,
                         int gatos, int conejos, int vacunas) {
        this.totalRecaudado = totalRecaudado;
        this.cantidadAtenciones = cantidadAtenciones;
        this.perros = perros;
        this.gatos = gatos;
        this.conejos = conejos;
        this.vacunas = vacunas;
    }

    public BigDecimal getTotalRecaudado() {
        return totalRecaudado;
    }

    public int getCantidadAtenciones() {
        return cantidadAtenciones;
    }

    public int getPerros() {
        return perros;
    }

    public int getGatos() {
        return gatos;
    }

    public int getConejos() {
        return conejos;
    }

    public int getVacunas() {
        return vacunas;
    }
}
