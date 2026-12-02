import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Clinica {
    private static final String[] HORARIOS = {
        "09:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00"
    };

    private final ArrayList<Paciente> pacientes = new ArrayList<Paciente>();
    private final ArrayList<Cita> citas = new ArrayList<Cita>();
    private final Atencion atencion = new Atencion();

    public Clinica() {
        cargarPacientesDePrueba();
    }

    private void cargarPacientesDePrueba() {
        pacientes.add(new Paciente(new Perro("Firulais", 12, 30), "Andrés Mora", "0991234567"));
        pacientes.add(new Paciente(new Gato("Misha", 3, 4.5), "Carla Vega", "0987654321"));
        pacientes.add(new Paciente(new Conejo("Tambor", 2, 1.8), "Carla Vega", "0987654321"));
        pacientes.add(new Paciente(new Perro("Rocky", 4, 12), "Pedro Ruiz", "0975551234"));
    }

    public Paciente registrarPaciente(Animal animal, String nombreDueno, String telefonoDueno) {
        Paciente paciente = new Paciente(animal, nombreDueno, telefonoDueno);
        pacientes.add(paciente);
        return paciente;
    }

    public List<Paciente> getPacientes() {
        return Collections.unmodifiableList(pacientes);
    }

    public List<Paciente> buscarPorDueno(String nombreDueno) {
        ArrayList<Paciente> encontrados = new ArrayList<Paciente>();
        if (nombreDueno == null || nombreDueno.trim().isEmpty()) {
            return encontrados;
        }
        String busqueda = nombreDueno.trim().toLowerCase();
        for (Paciente paciente : pacientes) {
            if (paciente.getNombreDueno().toLowerCase().contains(busqueda)) {
                encontrados.add(paciente);
            }
        }
        return encontrados;
    }

    public String[] getHorarios() {
        return HORARIOS.clone();
    }

    public List<String> getHorariosDisponibles(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("Debe seleccionar una fecha.");
        }
        ArrayList<String> disponibles = new ArrayList<String>();
        for (String horario : HORARIOS) {
            if (buscarCita(fecha, horario) == null) {
                disponibles.add(horario);
            }
        }
        return disponibles;
    }

    public Cita registrarAtencion(LocalDate fecha, String horario, Paciente paciente, int cantidadVacunas) {
        if (fecha == null) {
            throw new IllegalArgumentException("Debe seleccionar una fecha.");
        }
        if (!esHorarioValido(horario)) {
            throw new IllegalArgumentException("El horario seleccionado no está disponible en la agenda.");
        }
        if (paciente == null || !pacientes.contains(paciente)) {
            throw new IllegalArgumentException("El paciente seleccionado no existe en la clínica.");
        }
        if (buscarCita(fecha, horario) != null) {
            throw new IllegalArgumentException("Ese turno ya está ocupado. Seleccione otro horario.");
        }

        DesgloseCobro cobro = atencion.calcularCobro(paciente, cantidadVacunas);
        Cita cita = new Cita(fecha, horario, paciente, cobro);
        citas.add(cita);
        return cita;
    }

    public List<Cita> getCitas(LocalDate fecha) {
        ArrayList<Cita> resultado = new ArrayList<Cita>();
        for (Cita cita : citas) {
            if (cita.getFecha().equals(fecha)) {
                resultado.add(cita);
            }
        }
        return Collections.unmodifiableList(resultado);
    }

    public ReporteDiario generarReporte(LocalDate fecha) {
        BigDecimal total = BigDecimal.ZERO;
        int perros = 0;
        int gatos = 0;
        int conejos = 0;
        int vacunas = 0;
        List<Cita> atencionesDelDia = getCitas(fecha);

        for (Cita cita : atencionesDelDia) {
            total = total.add(cita.getCobro().getTotal());
            vacunas += cita.getCobro().getCantidadVacunas();
            String especie = cita.getPaciente().getAnimal().getEspecie();
            if ("Perro".equals(especie)) {
                perros++;
            } else if ("Gato".equals(especie)) {
                gatos++;
            } else if ("Conejo".equals(especie)) {
                conejos++;
            }
        }
        return new ReporteDiario(total, atencionesDelDia.size(), perros, gatos, conejos, vacunas);
    }

    private Cita buscarCita(LocalDate fecha, String horario) {
        for (Cita cita : citas) {
            if (cita.getFecha().equals(fecha) && cita.getHorario().equals(horario)) {
                return cita;
            }
        }
        return null;
    }

    private boolean esHorarioValido(String horario) {
        if (horario == null) {
            return false;
        }
        for (String hora : HORARIOS) {
            if (hora.equals(horario)) {
                return true;
            }
        }
        return false;
    }
}
