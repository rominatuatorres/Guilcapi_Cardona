import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class Main extends JFrame {
    private static final Color COLOR_FONDO = new Color(242, 247, 248);
    private static final Color COLOR_TEXTO = new Color(38, 56, 61);
    private static final Color COLOR_PRIMARIO = new Color(20, 112, 111);
    private static final Color COLOR_ACENTO = new Color(236, 173, 79);

    private final Clinica clinica = new Clinica();
    private final NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(java.util.Locale.US);

    private final DefaultTableModel modeloPacientes = crearModelo(
            new String[] {"Ficha", "Mascota", "Especie", "Edad", "Peso (kg)", "Dueño", "Teléfono"});
    private final JTable tablaPacientes = new JTable(modeloPacientes);
    private final JTextField buscarDueno = new JTextField(18);

    private final JComboBox<Paciente> selectorPaciente = new JComboBox<Paciente>();
    private final JTextField fechaCita = new JTextField(LocalDate.now().toString(), 10);
    private final JComboBox<String> selectorHorario = new JComboBox<String>();
    private final JSpinner selectorVacunas = new JSpinner(new SpinnerNumberModel(0, 0, 3, 1));
    private final DefaultTableModel modeloCitas = crearModelo(
            new String[] {"Hora", "Ficha", "Paciente", "Dueño", "Vacunas", "Consulta", "Vacunas ($)", "Total"});
    private final JTable tablaCitas = new JTable(modeloCitas);

    private final JTextField fechaReporte = new JTextField(LocalDate.now().toString(), 10);
    private final JLabel valorTotal = new JLabel("$0.00");
    private final JLabel valorAtenciones = new JLabel("0");
    private final JLabel valorPerros = new JLabel("0");
    private final JLabel valorGatos = new JLabel("0");
    private final JLabel valorConejos = new JLabel("0");
    private final JLabel valorVacunas = new JLabel("0");

    public Main() {
        super("Clínica Veterinaria San Roque");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(960, 640));
        setSize(1180, 760);
        setLocationRelativeTo(null);

        JPanel contenido = new JPanel(new BorderLayout(12, 12));
        contenido.setBorder(BorderFactory.createEmptyBorder(18, 22, 20, 22));
        contenido.setBackground(COLOR_FONDO);
        contenido.add(crearEncabezado(), BorderLayout.NORTH);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.setFont(new Font("SansSerif", Font.BOLD, 14));
        pestanas.setBackground(Color.WHITE);
        pestanas.addTab("Pacientes", crearPanelPacientes());
        pestanas.addTab("Agenda y cobro", crearPanelAgenda());
        pestanas.addTab("Cierre del día", crearPanelReporte());
        contenido.add(pestanas, BorderLayout.CENTER);
        setContentPane(contenido);

        actualizarPacientes(clinica.getPacientes());
        actualizarSelectorPacientes();
        actualizarHorarios();
        actualizarCitas();
        actualizarReporte();
    }

    private JPanel crearEncabezado() {
        JPanel panel = new PanelDegradado();
        panel.setLayout(new BorderLayout(12, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        panel.setPreferredSize(new Dimension(900, 112));
        JLabel titulo = new JLabel("San Roque");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 30));
        titulo.setForeground(Color.WHITE);
        JLabel subtitulo = new JLabel("CLÍNICA VETERINARIA  |  Gestión de pacientes, turnos y cobros");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(220, 244, 241));
        JPanel textos = new JPanel(new BorderLayout(0, 4));
        textos.setOpaque(false);
        textos.add(titulo, BorderLayout.NORTH);
        textos.add(subtitulo, BorderLayout.SOUTH);

        JLabel horario = new JLabel("  AGENDA DIARIA   09:00 – 16:00  ");
        horario.setFont(new Font("SansSerif", Font.BOLD, 12));
        horario.setForeground(new Color(42, 59, 57));
        horario.setOpaque(true);
        horario.setBackground(new Color(255, 224, 161));
        horario.setBorder(BorderFactory.createEmptyBorder(9, 8, 9, 8));
        panel.add(textos, BorderLayout.CENTER);
        panel.add(horario, BorderLayout.EAST);
        return panel;
    }

    private JPanel crearPanelPacientes() {
        JPanel panel = crearPanelContenido();
        panel.setLayout(new BorderLayout(12, 12));
        panel.add(crearTituloSeccion("Pacientes", "Consulta las fichas o registra una nueva mascota."),
                BorderLayout.NORTH);

        JPanel busqueda = new JPanel(new BorderLayout(8, 0));
        busqueda.setBackground(Color.WHITE);
        busqueda.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        JPanel controles = new JPanel();
        controles.setOpaque(false);
        JLabel etiquetaBusqueda = new JLabel("Buscar por dueño:");
        etiquetaBusqueda.setForeground(COLOR_TEXTO);
        controles.add(etiquetaBusqueda);
        estilizarCampo(buscarDueno);
        controles.add(buscarDueno);
        JButton botonBuscar = crearBoton("Buscar", COLOR_PRIMARIO, Color.WHITE);
        JButton botonMostrarTodos = crearBoton("Mostrar todos", new Color(232, 240, 241), COLOR_TEXTO);
        JButton botonNuevo = crearBoton("+ Registrar paciente", COLOR_ACENTO, new Color(51, 53, 49));
        controles.add(botonBuscar);
        controles.add(botonMostrarTodos);
        busqueda.add(controles, BorderLayout.CENTER);
        busqueda.add(botonNuevo, BorderLayout.EAST);

        JPanel tabla = crearTarjetaTabla(tablaPacientes);
        JPanel cuerpo = new JPanel(new BorderLayout(0, 10));
        cuerpo.setOpaque(false);
        cuerpo.add(busqueda, BorderLayout.NORTH);
        cuerpo.add(tabla, BorderLayout.CENTER);
        panel.add(cuerpo, BorderLayout.CENTER);

        botonBuscar.addActionListener(event -> {
            String texto = buscarDueno.getText().trim();
            if (texto.isEmpty()) {
                mostrarError("Escriba el nombre del dueño para buscar.");
                return;
            }
            List<Paciente> resultados = clinica.buscarPorDueno(texto);
            actualizarPacientes(resultados);
            if (resultados.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No se encontraron pacientes para ese dueño.",
                        "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        buscarDueno.addActionListener(event -> botonBuscar.doClick());
        botonMostrarTodos.addActionListener(event -> actualizarPacientes(clinica.getPacientes()));
        botonNuevo.addActionListener(event -> mostrarFormularioPaciente());
        return panel;
    }

    private JPanel crearPanelAgenda() {
        JPanel panel = crearPanelContenido();
        panel.setLayout(new BorderLayout(12, 12));
        panel.add(crearTituloSeccion("Agenda y cobro",
                "Elige la fecha y un turno libre; el cobro se calcula al confirmar la atención."),
                BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(224, 233, 234)),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 7, 5, 7);
        c.anchor = GridBagConstraints.WEST;

        agregarCampo(formulario, c, 0, "Fecha (AAAA-MM-DD):", fechaCita);
        estilizarCampo(fechaCita);
        JButton botonActualizar = crearBoton("↻ Ver turnos libres", new Color(232, 240, 241), COLOR_TEXTO);
        c.gridx = 2;
        c.gridy = 0;
        formulario.add(botonActualizar, c);
        agregarCampo(formulario, c, 1, "Paciente:", selectorPaciente);
        agregarCampo(formulario, c, 2, "Turno:", selectorHorario);
        agregarCampo(formulario, c, 3, "Vacunas (0 a 3):", selectorVacunas);
        JButton botonAtender = crearBoton("✓  Asignar, atender y cobrar", COLOR_PRIMARIO, Color.WHITE);
        c.gridx = 1;
        c.gridy = 4;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        formulario.add(botonAtender, c);

        JPanel tarjetaTabla = crearTarjetaTabla(tablaCitas);
        JPanel cuerpo = new JPanel(new BorderLayout(0, 12));
        cuerpo.setOpaque(false);
        cuerpo.add(formulario, BorderLayout.NORTH);
        cuerpo.add(tarjetaTabla, BorderLayout.CENTER);
        panel.add(cuerpo, BorderLayout.CENTER);

        botonActualizar.addActionListener(event -> {
            try {
                LocalDate.parse(fechaCita.getText().trim());
                actualizarHorarios();
                actualizarCitas();
            } catch (DateTimeParseException ex) {
                mostrarError("La fecha debe tener el formato AAAA-MM-DD.");
            }
        });
        fechaCita.addActionListener(event -> botonActualizar.doClick());
        botonAtender.addActionListener(event -> guardarAtencion());
        return panel;
    }

    private JPanel crearPanelReporte() {
        JPanel panel = crearPanelContenido();
        panel.setLayout(new BorderLayout(12, 12));
        panel.add(crearTituloSeccion("Cierre del día",
                "Resumen de recaudación, atenciones por especie y vacunas aplicadas."),
                BorderLayout.NORTH);

        JPanel filtro = new JPanel();
        filtro.setBackground(Color.WHITE);
        filtro.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        JLabel etiquetaFecha = new JLabel("Fecha (AAAA-MM-DD):");
        etiquetaFecha.setForeground(COLOR_TEXTO);
        filtro.add(etiquetaFecha);
        estilizarCampo(fechaReporte);
        filtro.add(fechaReporte);
        JButton botonActualizar = crearBoton("Generar reporte", COLOR_PRIMARIO, Color.WHITE);
        filtro.add(botonActualizar);

        JPanel resumen = new JPanel(new GridBagLayout());
        resumen.setBackground(Color.WHITE);
        resumen.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(224, 233, 234)),
                BorderFactory.createEmptyBorder(20, 24, 20, 24)));
        agregarResumen(resumen, 0, "Total recaudado:", valorTotal);
        agregarResumen(resumen, 1, "Atenciones:", valorAtenciones);
        agregarResumen(resumen, 2, "Perros:", valorPerros);
        agregarResumen(resumen, 3, "Gatos:", valorGatos);
        agregarResumen(resumen, 4, "Conejos:", valorConejos);
        agregarResumen(resumen, 5, "Vacunas aplicadas:", valorVacunas);
        JPanel contenido = new JPanel(new BorderLayout(0, 12));
        contenido.setOpaque(false);
        contenido.add(filtro, BorderLayout.NORTH);
        contenido.add(resumen, BorderLayout.CENTER);
        panel.add(contenido, BorderLayout.CENTER);

        botonActualizar.addActionListener(event -> {
            try {
                LocalDate.parse(fechaReporte.getText().trim());
                actualizarReporte();
            } catch (DateTimeParseException ex) {
                mostrarError("La fecha debe tener el formato AAAA-MM-DD.");
            }
        });
        fechaReporte.addActionListener(event -> botonActualizar.doClick());
        return panel;
    }

    private void mostrarFormularioPaciente() {
        JTextField nombreAnimal = new JTextField(15);
        JComboBox<String> especie = new JComboBox<String>(new String[] {"Perro", "Gato", "Conejo"});
        JTextField edad = new JTextField(5);
        JTextField peso = new JTextField(7);
        JTextField dueno = new JTextField(15);
        JTextField telefono = new JTextField(12);

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 5, 4, 5);
        c.anchor = GridBagConstraints.WEST;
        agregarCampo(formulario, c, 0, "Nombre de mascota:", nombreAnimal);
        agregarCampo(formulario, c, 1, "Especie:", especie);
        agregarCampo(formulario, c, 2, "Edad en años:", edad);
        agregarCampo(formulario, c, 3, "Peso en kg:", peso);
        agregarCampo(formulario, c, 4, "Nombre del dueño:", dueno);
        agregarCampo(formulario, c, 5, "Teléfono:", telefono);

        int respuesta = JOptionPane.showConfirmDialog(this, formulario, "Registrar paciente",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (respuesta != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            int edadAnimal = Integer.parseInt(edad.getText().trim());
            double pesoAnimal = Double.parseDouble(peso.getText().trim().replace(',', '.'));
            Animal animal = crearAnimal((String) especie.getSelectedItem(), nombreAnimal.getText(),
                    edadAnimal, pesoAnimal);
            Paciente nuevo = clinica.registrarPaciente(animal, dueno.getText(), telefono.getText());
            actualizarPacientes(clinica.getPacientes());
            actualizarSelectorPacientes();
            JOptionPane.showMessageDialog(this, "Paciente registrado con ficha " + nuevo.getNumeroFicha() + ".",
                    "Registro completado", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            mostrarError("La edad debe ser un número entero y el peso debe ser un número válido.");
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private Animal crearAnimal(String especie, String nombre, int edad, double peso) {
        if ("Perro".equals(especie)) {
            return new Perro(nombre, edad, peso);
        }
        if ("Gato".equals(especie)) {
            return new Gato(nombre, edad, peso);
        }
        if ("Conejo".equals(especie)) {
            return new Conejo(nombre, edad, peso);
        }
        throw new IllegalArgumentException("La especie seleccionada no está permitida.");
    }

    private void guardarAtencion() {
        try {
            LocalDate fecha = LocalDate.parse(fechaCita.getText().trim());
            Paciente paciente = (Paciente) selectorPaciente.getSelectedItem();
            String horario = (String) selectorHorario.getSelectedItem();
            int vacunas = (Integer) selectorVacunas.getValue();
            Cita cita = clinica.registrarAtencion(fecha, horario, paciente, vacunas);

            actualizarHorarios();
            actualizarCitas();
            fechaReporte.setText(fecha.toString());
            actualizarReporte();

            DesgloseCobro cobro = cita.getCobro();
            String mensaje = "Ficha " + paciente.getNumeroFicha() + " - " + paciente.getAnimal().getNombre()
                    + "\nConsulta: " + moneda(cobro.getConsulta())
                    + "\nVacunas (" + vacunas + "): " + moneda(cobro.getVacunas())
                    + "\nTOTAL: " + moneda(cobro.getTotal());
            JOptionPane.showMessageDialog(this, mensaje, "Atención registrada y cobrada",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (DateTimeParseException ex) {
            mostrarError("La fecha debe tener el formato AAAA-MM-DD.");
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void actualizarPacientes(List<Paciente> pacientes) {
        modeloPacientes.setRowCount(0);
        for (Paciente paciente : pacientes) {
            Animal animal = paciente.getAnimal();
            modeloPacientes.addRow(new Object[] {
                paciente.getNumeroFicha(), animal.getNombre(), animal.getEspecie(), animal.getEdad(),
                animal.getPeso(), paciente.getNombreDueno(), paciente.getTelefonoDueno()
            });
        }
    }

    private void actualizarSelectorPacientes() {
        selectorPaciente.removeAllItems();
        for (Paciente paciente : clinica.getPacientes()) {
            selectorPaciente.addItem(paciente);
        }
    }

    private void actualizarHorarios() {
        try {
            LocalDate fecha = LocalDate.parse(fechaCita.getText().trim());
            List<String> disponibles = clinica.getHorariosDisponibles(fecha);
            selectorHorario.removeAllItems();
            for (String horario : disponibles) {
                selectorHorario.addItem(horario);
            }
            selectorHorario.setEnabled(!disponibles.isEmpty());
        } catch (DateTimeParseException ex) {
            selectorHorario.removeAllItems();
            selectorHorario.setEnabled(false);
        }
    }

    private void actualizarCitas() {
        modeloCitas.setRowCount(0);
        try {
            LocalDate fecha = LocalDate.parse(fechaCita.getText().trim());
            for (Cita cita : clinica.getCitas(fecha)) {
                Paciente paciente = cita.getPaciente();
                DesgloseCobro cobro = cita.getCobro();
                modeloCitas.addRow(new Object[] {
                    cita.getHorario(), paciente.getNumeroFicha(), paciente.getAnimal().getNombre(),
                    paciente.getNombreDueno(), cobro.getCantidadVacunas(), moneda(cobro.getConsulta()),
                    moneda(cobro.getVacunas()), moneda(cobro.getTotal())
                });
            }
        } catch (DateTimeParseException ex) {
            modeloCitas.setRowCount(0);
        }
    }

    private void actualizarReporte() {
        try {
            LocalDate fecha = LocalDate.parse(fechaReporte.getText().trim());
            ReporteDiario reporte = clinica.generarReporte(fecha);
            valorTotal.setText(moneda(reporte.getTotalRecaudado()));
            valorAtenciones.setText(String.valueOf(reporte.getCantidadAtenciones()));
            valorPerros.setText(String.valueOf(reporte.getPerros()));
            valorGatos.setText(String.valueOf(reporte.getGatos()));
            valorConejos.setText(String.valueOf(reporte.getConejos()));
            valorVacunas.setText(String.valueOf(reporte.getVacunas()));
        } catch (DateTimeParseException ex) {
            mostrarError("La fecha del reporte debe tener el formato AAAA-MM-DD.");
        }
    }

    private String moneda(BigDecimal valor) {
        return formatoMoneda.format(valor);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Revise los datos", JOptionPane.ERROR_MESSAGE);
    }

    private static DefaultTableModel crearModelo(String[] columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    private static void agregarCampo(JPanel panel, GridBagConstraints c, int fila,
                                     String etiqueta, java.awt.Component campo) {
        c.gridwidth = 1;
        c.fill = GridBagConstraints.NONE;
        c.gridx = 0;
        c.gridy = fila;
        panel.add(new JLabel(etiqueta), c);
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(campo, c);
    }

    private static void agregarResumen(JPanel panel, int fila, String etiqueta, JLabel valor) {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 12, 8, 12);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;
        c.gridy = fila;
        panel.add(new JLabel(etiqueta), c);
        c.gridx = 1;
        valor.setFont(new Font("SansSerif", Font.BOLD, 15));
        panel.add(valor, c);
    }

    private JPanel crearPanelContenido() {
        JPanel panel = new JPanel();
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        return panel;
    }

    private JPanel crearTituloSeccion(String titulo, String descripcion) {
        JPanel panel = new JPanel(new BorderLayout(0, 4));
        panel.setOpaque(false);
        JLabel encabezado = new JLabel(titulo);
        encabezado.setFont(new Font("SansSerif", Font.BOLD, 21));
        encabezado.setForeground(new Color(34, 73, 78));
        JLabel detalle = new JLabel(descripcion);
        detalle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        detalle.setForeground(new Color(105, 122, 126));
        panel.add(encabezado, BorderLayout.NORTH);
        panel.add(detalle, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearTarjetaTabla(JTable tabla) {
        JPanel tarjeta = new JPanel(new BorderLayout());
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createLineBorder(new Color(224, 233, 234)));
        estilizarTabla(tabla);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);
        tarjeta.add(scroll, BorderLayout.CENTER);
        return tarjeta;
    }

    private void estilizarTabla(JTable tabla) {
        tabla.setRowHeight(30);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabla.setForeground(COLOR_TEXTO);
        tabla.setGridColor(new Color(232, 238, 239));
        tabla.setShowVerticalLines(false);
        tabla.setSelectionBackground(new Color(210, 235, 231));
        tabla.setSelectionForeground(COLOR_TEXTO);
        tabla.setFillsViewportHeight(true);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setBackground(new Color(38, 82, 86));
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 34));
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean selected, boolean focused, int row, int column) {
                Component celda = super.getTableCellRendererComponent(
                        table, value, selected, focused, row, column);
                if (!selected) {
                    celda.setBackground(row % 2 == 0 ? Color.WHITE : new Color(246, 249, 249));
                }
                setBorder(BorderFactory.createEmptyBorder(0, 9, 0, 9));
                return celda;
            }
        };
        for (int columna = 0; columna < tabla.getColumnCount(); columna++) {
            tabla.getColumnModel().getColumn(columna).setCellRenderer(renderer);
        }
    }

    private JButton crearBoton(String texto, Color fondo, Color textoColor) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 12));
        boton.setForeground(textoColor);
        boton.setBackground(fondo);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(fondo.darker()),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        boton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        return boton;
    }

    private void estilizarCampo(JComponent campo) {
        campo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campo.setForeground(COLOR_TEXTO);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(202, 217, 219)),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
    }

    private static class PanelDegradado extends JPanel {
        private PanelDegradado() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            int ancho = getWidth();
            int alto = getHeight();
            g.setPaint(new java.awt.GradientPaint(0, 0, new Color(25, 115, 113),
                    ancho, alto, new Color(35, 75, 96)));
            g.fillRoundRect(0, 0, ancho, alto, 18, 18);
            g.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UIManager.put("TabbedPane.selected", Color.WHITE);
            UIManager.put("TabbedPane.contentAreaColor", COLOR_FONDO);
            UIManager.put("TabbedPane.focus", new Color(190, 219, 216));
            UIManager.put("OptionPane.messageFont", new Font("SansSerif", Font.PLAIN, 13));
            new Main().setVisible(true);
        });
    }
}
