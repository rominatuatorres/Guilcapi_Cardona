import java.time.LocalDate;

public class Cita {
    private final LocalDate fecha;
    private final String horario;
    private final Paciente paciente;
    private final DesgloseCobro cobro;

    public Cita(LocalDate fecha, String horario, Paciente paciente, DesgloseCobro cobro) {
        this.fecha = fecha;
        this.horario = horario;
        this.paciente = paciente;
        this.cobro = cobro;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getHorario() {
        return horario;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public DesgloseCobro getCobro() {
        return cobro;
    }
}
