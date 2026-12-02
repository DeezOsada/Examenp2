import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class VentanaClinica extends JFrame {
    private static final Color FONDO = new Color(248, 247, 242);
    private static final Color TINTA = new Color(48, 62, 57);
    private static final Color VERDE = new Color(57, 118, 91);
    private static final Color VERDE_CLARO = new Color(226, 239, 226);
    private static final Color DURAZNO = new Color(250, 229, 207);
    private static final Color LILA = new Color(235, 229, 246);
    private static final Color BORDE = new Color(230, 229, 220);

    private final Clinica clinica;
    private final JLabel estadoTurnos = new JLabel("", SwingConstants.CENTER);
    private final JTabbedPane pestanas = new JTabbedPane();
    private final DefaultTableModel pacientesModelo = modeloNoEditable(
            "Ficha", "Nombre", "Especie", "Edad", "Peso (kg)", "Dueño", "Teléfono");
    private final DefaultTableModel agendaModelo = modeloNoEditable(
            "Hora", "Estado", "Paciente", "Dueño");
    private final DefaultTableModel resumenModelo = modeloNoEditable("Indicador", "Resultado");
    private JTable pacientesTabla;
    private JTable agendaTabla;
    private JTable resumenTabla;
    private JTextField buscarCampo;
    private JTextField campoNombre;
    private JTextField campoEdad;
    private JTextField campoPeso;
    private JTextField campoDueno;
    private JTextField campoTelefono;
    private JComboBox<String> campoEspecie;
    private JComboBox<String> campoTurno;
    private JComboBox<String> campoPacienteAtencion;
    private JSpinner campoVacunas;
    private JLabel mensajeRegistro;
    private JLabel resultadoAtencion;
    private JLabel mensajeBusqueda;

    public VentanaClinica(Clinica clinica) {
        this.clinica = clinica;
        setTitle("San Roque | Clínica Veterinaria");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(980, 680));
        setSize(1100, 760);
        setLocationRelativeTo(null);
        getContentPane().setBackground(FONDO);
        setJMenuBar(crearBarraMenu());

        JPanel raiz = new JPanel(new BorderLayout(0, 18));
        raiz.setBackground(FONDO);
        raiz.setBorder(BorderFactory.createEmptyBorder(22, 28, 20, 28));
        raiz.add(crearEncabezado(), BorderLayout.NORTH);
        raiz.add(crearPestanas(), BorderLayout.CENTER);
        estadoTurnos.setFont(new Font("SansSerif", Font.PLAIN, 12));
        estadoTurnos.setForeground(new Color(103, 116, 105));
        raiz.add(estadoTurnos, BorderLayout.SOUTH);
        setContentPane(raiz);
        actualizarDatos();
    }

    private JMenuBar crearBarraMenu() {
        JMenuBar barra = new JMenuBar();
        barra.setBackground(Color.WHITE);
        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem salir = new JMenuItem("Salir");
        salir.addActionListener(evento -> dispose());
        menuArchivo.add(salir);

        JMenu menuIr = new JMenu("Ir a");
        agregarNavegacion(menuIr, "Inicio", 0);
        agregarNavegacion(menuIr, "Pacientes", 1);
        agregarNavegacion(menuIr, "Registrar paciente", 2);
        agregarNavegacion(menuIr, "Agenda", 3);
        agregarNavegacion(menuIr, "Atender y cobrar", 4);
        agregarNavegacion(menuIr, "Caja y resumen", 5);

        JMenu menuAcciones = new JMenu("Acciones");
        JMenuItem nuevo = new JMenuItem("Registrar paciente");
        nuevo.addActionListener(evento -> pestanas.setSelectedIndex(2));
        JMenuItem atender = new JMenuItem("Atender y cobrar");
        atender.addActionListener(evento -> pestanas.setSelectedIndex(4));
        menuAcciones.add(nuevo);
        menuAcciones.add(atender);
        barra.add(menuArchivo);
        barra.add(menuIr);
        barra.add(menuAcciones);
        return barra;
    }

    private void agregarNavegacion(JMenu menu, String texto, int indice) {
        JMenuItem item = new JMenuItem(texto);
        item.addActionListener(evento -> pestanas.setSelectedIndex(indice));
        menu.add(item);
    }

    private JPanel crearEncabezado() {
        JPanel cabecera = new JPanel(new BorderLayout(16, 0));
        cabecera.setOpaque(false);
        JPanel marca = new JPanel(new BorderLayout(14, 0));
        marca.setOpaque(false);
        JLabel insignia = new JLabel("SR", SwingConstants.CENTER);
        insignia.setOpaque(true);
        insignia.setBackground(VERDE);
        insignia.setForeground(Color.WHITE);
        insignia.setFont(new Font("SansSerif", Font.BOLD, 19));
        insignia.setPreferredSize(new Dimension(54, 54));
        insignia.setBorder(BorderFactory.createLineBorder(VERDE, 1, true));

        JPanel titulos = new JPanel(new GridLayout(2, 1, 0, 3));
        titulos.setOpaque(false);
        JLabel titulo = new JLabel("San Roque");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        titulo.setForeground(TINTA);
        JLabel subtitulo = new JLabel("Clínica veterinaria  ·  Agenda diaria");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(110, 119, 108));
        titulos.add(titulo);
        titulos.add(subtitulo);
        marca.add(insignia, BorderLayout.WEST);
        marca.add(titulos, BorderLayout.CENTER);

        JButton nuevo = boton("＋  Nuevo paciente", VERDE, Color.WHITE);
        nuevo.addActionListener(evento -> pestanas.setSelectedIndex(2));
        cabecera.add(marca, BorderLayout.WEST);
        cabecera.add(nuevo, BorderLayout.EAST);
        return cabecera;
    }

    private JTabbedPane crearPestanas() {
        pestanas.setFont(new Font("SansSerif", Font.BOLD, 13));
        pestanas.setForeground(TINTA);
        pestanas.setBackground(FONDO);
        pestanas.addTab("  Inicio  ", crearInicio());
        pestanas.addTab("  Pacientes  ", crearPanelPacientes());
        pestanas.addTab("  Registrar  ", crearPanelRegistro());
        pestanas.addTab("  Agenda  ", crearPanelAgenda());
        pestanas.addTab("  Atender  ", crearPanelAtencion());
        pestanas.addTab("  Caja y resumen  ", crearPanelResumen());
        return pestanas;
    }

    private JPanel crearInicio() {
        JPanel contenido = panelTransparente(new BorderLayout(0, 18));
        JPanel bienvenida = new JPanel(new BorderLayout(15, 5));
        bienvenida.setBackground(VERDE_CLARO);
        bienvenida.setBorder(BorderFactory.createEmptyBorder(22, 25, 22, 20));
        JPanel textos = panelTransparente(new GridLayout(3, 1, 0, 4));
        JLabel saludo = new JLabel("¡Hola, equipo San Roque!");
        saludo.setFont(new Font("SansSerif", Font.BOLD, 22));
        saludo.setForeground(TINTA);
        JLabel descripcion = new JLabel("Todo listo para cuidar a sus pacientes de hoy.");
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 14));
        descripcion.setForeground(new Color(76, 97, 81));
        JLabel nota = new JLabel("Organiza las citas, registra visitas y lleva las cuentas desde aquí.");
        nota.setFont(new Font("SansSerif", Font.PLAIN, 12));
        nota.setForeground(new Color(91, 108, 94));
        textos.add(saludo);
        textos.add(descripcion);
        textos.add(nota);
        bienvenida.add(textos, BorderLayout.CENTER);
        bienvenida.add(new PetIllustration(), BorderLayout.EAST);

        JPanel tarjetas = new JPanel(new GridLayout(1, 3, 14, 0));
        tarjetas.setOpaque(false);
        tarjetas.add(crearTarjeta("PACIENTES", String.valueOf(clinica.getPacientes().size()),
                "Fichas registradas", LILA, "♡"));
        tarjetas.add(crearTarjeta("TURNOS LIBRES",
                String.valueOf(clinica.getTurnosDisponibles().size()),
                "De 09:00 a 16:00", VERDE_CLARO, "◷"));
        tarjetas.add(crearTarjeta("ATENCIONES", String.valueOf(
                clinica.getResumenDiario().getTotalAtenciones()),
                "Registradas hoy", DURAZNO, "✚"));

        JPanel accesos = panelTransparente(new GridLayout(1, 3, 14, 0));
        accesos.add(crearAcceso("Registrar paciente", "Añadir una nueva ficha",
                () -> pestanas.setSelectedIndex(2), LILA));
        accesos.add(crearAcceso("Ver agenda", "Consultar horarios disponibles",
                () -> pestanas.setSelectedIndex(3), VERDE_CLARO));
        accesos.add(crearAcceso("Atender y cobrar", "Registrar visita y vacunas",
                () -> pestanas.setSelectedIndex(4), DURAZNO));

        JPanel centro = panelTransparente(new BorderLayout(0, 18));
        centro.add(tarjetas, BorderLayout.NORTH);
        centro.add(accesos, BorderLayout.CENTER);
        contenido.add(bienvenida, BorderLayout.NORTH);
        contenido.add(centro, BorderLayout.CENTER);
        return contenido;
    }

    private JPanel crearTarjeta(String titulo, String valor, String detalle, Color fondo, String simbolo) {
        JPanel tarjeta = new JPanel(new BorderLayout(10, 4));
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                BorderFactory.createEmptyBorder(15, 17, 15, 17)));
        JPanel texto = panelTransparente(new GridLayout(3, 1, 0, 2));
        JLabel sobrelinea = new JLabel(titulo);
        sobrelinea.setFont(new Font("SansSerif", Font.BOLD, 10));
        sobrelinea.setForeground(new Color(112, 121, 112));
        JLabel numero = new JLabel(valor);
        numero.setFont(new Font("SansSerif", Font.BOLD, 25));
        numero.setForeground(TINTA);
        JLabel descripcion = new JLabel(detalle);
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 11));
        descripcion.setForeground(new Color(120, 126, 117));
        texto.add(sobrelinea);
        texto.add(numero);
        texto.add(descripcion);
        JLabel icono = new JLabel(simbolo, SwingConstants.CENTER);
        icono.setOpaque(true);
        icono.setBackground(fondo);
        icono.setForeground(VERDE);
        icono.setFont(new Font("SansSerif", Font.BOLD, 22));
        icono.setPreferredSize(new Dimension(43, 43));
        tarjeta.add(texto, BorderLayout.CENTER);
        tarjeta.add(icono, BorderLayout.EAST);
        return tarjeta;
    }

    private JPanel crearAcceso(String titulo, String subtitulo, Runnable accion, Color acento) {
        JPanel tarjeta = new JPanel(new BorderLayout(0, 9));
        tarjeta.setBackground(acento);
        tarjeta.setBorder(BorderFactory.createEmptyBorder(17, 17, 17, 17));
        JLabel nombre = new JLabel(titulo);
        nombre.setFont(new Font("SansSerif", Font.BOLD, 15));
        nombre.setForeground(TINTA);
        JLabel ayuda = new JLabel(subtitulo);
        ayuda.setFont(new Font("SansSerif", Font.PLAIN, 12));
        ayuda.setForeground(new Color(86, 97, 87));
        JButton abrir = boton("Abrir  ›", Color.WHITE, VERDE);
        abrir.addActionListener(evento -> accion.run());
        JPanel textos = panelTransparente(new GridLayout(2, 1, 0, 5));
        textos.add(nombre);
        textos.add(ayuda);
        tarjeta.add(textos, BorderLayout.CENTER);
        tarjeta.add(abrir, BorderLayout.SOUTH);
        return tarjeta;
    }

    private JPanel crearPanelPacientes() {
        JPanel panel = panelSeccion();
        panel.add(tituloSeccion("Pacientes", "Consulta las fichas y encuentra mascotas por su dueño."),
                BorderLayout.NORTH);
        buscarCampo = new JTextField();
        buscarCampo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        buscarCampo.setPreferredSize(new Dimension(260, 34));
        JButton buscar = boton("Buscar", VERDE, Color.WHITE);
        JButton todos = boton("Mostrar todos", Color.WHITE, VERDE);
        JButton registrar = boton("＋ Registrar", Color.WHITE, VERDE);
        JPanel herramientas = new JPanel(new FlowLayout(FlowLayout.LEFT, 9, 0));
        herramientas.setOpaque(false);
        herramientas.add(new JLabel("Mascota o dueño:"));
        herramientas.add(buscarCampo);
        herramientas.add(buscar);
        herramientas.add(todos);
        herramientas.add(registrar);
        buscar.addActionListener(evento -> filtrarPacientes(buscarCampo.getText()));
        buscarCampo.addActionListener(evento -> filtrarPacientes(buscarCampo.getText()));
        todos.addActionListener(evento -> {
            buscarCampo.setText("");
            actualizarPacientes(clinica.getPacientes());
            mensajeBusqueda.setText("Mostrando todos los pacientes.");
        });
        registrar.addActionListener(evento -> pestanas.setSelectedIndex(2));

        pacientesTabla = crearTabla(pacientesModelo);
        JPanel centro = panelTransparente(new BorderLayout(0, 13));
        centro.add(herramientas, BorderLayout.NORTH);
        centro.add(new JScrollPane(pacientesTabla), BorderLayout.CENTER);
        mensajeBusqueda = etiquetaEstado();
        centro.add(mensajeBusqueda, BorderLayout.SOUTH);
        panel.add(centro, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelRegistro() {
        JPanel panel = panelSeccion();
        panel.add(tituloSeccion("Registrar paciente",
                "Completa la ficha. El número se asigna automáticamente."), BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 14, 11));
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                BorderFactory.createEmptyBorder(20, 22, 20, 22)));
        campoNombre = campoTexto();
        campoEspecie = new JComboBox<>(new String[]{"Perro", "Gato", "Conejo"});
        campoEdad = campoTexto();
        campoPeso = campoTexto();
        campoDueno = campoTexto();
        campoTelefono = campoTexto();
        agregarCampo(formulario, "Nombre del animal", campoNombre);
        agregarCampo(formulario, "Especie", campoEspecie);
        agregarCampo(formulario, "Edad (años)", campoEdad);
        agregarCampo(formulario, "Peso (kg)", campoPeso);
        agregarCampo(formulario, "Nombre del dueño", campoDueno);
        agregarCampo(formulario, "Teléfono", campoTelefono);

        mensajeRegistro = etiquetaEstado();
        JButton guardar = boton("Guardar paciente", VERDE, Color.WHITE);
        guardar.addActionListener(evento -> guardarPaciente());
        JButton limpiar = boton("Limpiar", Color.WHITE, VERDE);
        limpiar.addActionListener(evento -> limpiarRegistro());
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        acciones.setOpaque(false);
        acciones.add(limpiar);
        acciones.add(guardar);

        JPanel centro = panelTransparente(new BorderLayout(0, 14));
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(mensajeRegistro, BorderLayout.CENTER);
        centro.add(acciones, BorderLayout.SOUTH);
        panel.add(centro, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelAgenda() {
        JPanel panel = panelSeccion();
        panel.add(tituloSeccion("Agenda de hoy", "Ocho turnos disponibles · de 09:00 a 16:00."),
                BorderLayout.NORTH);
        agendaTabla = crearTabla(agendaModelo);
        JButton atender = boton("Ir a atender y cobrar", VERDE, Color.WHITE);
        atender.addActionListener(evento -> pestanas.setSelectedIndex(4));
        JPanel centro = panelTransparente(new BorderLayout(0, 14));
        centro.add(new JScrollPane(agendaTabla), BorderLayout.CENTER);
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        acciones.setOpaque(false);
        acciones.add(atender);
        centro.add(acciones, BorderLayout.SOUTH);
        panel.add(centro, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelAtencion() {
        JPanel panel = panelSeccion();
        panel.add(tituloSeccion("Atender y cobrar",
                "Elige un turno libre, identifica al paciente y registra las vacunas."), BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 14, 12));
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                BorderFactory.createEmptyBorder(20, 22, 20, 22)));
        campoTurno = new JComboBox<>();
        campoPacienteAtencion = new JComboBox<>();
        campoVacunas = new JSpinner(new SpinnerNumberModel(0, 0, 3, 1));
        agregarCampo(formulario, "Turno disponible", campoTurno);
        agregarCampo(formulario, "Paciente (número de ficha)", campoPacienteAtencion);
        agregarCampo(formulario, "Vacunas (0 a 3)", campoVacunas);

        resultadoAtencion = etiquetaEstado();
        JButton confirmar = boton("Registrar atención y cobrar", VERDE, Color.WHITE);
        confirmar.addActionListener(evento -> registrarAtencion());
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        acciones.setOpaque(false);
        acciones.add(confirmar);

        JPanel centro = panelTransparente(new BorderLayout(0, 14));
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(resultadoAtencion, BorderLayout.CENTER);
        centro.add(acciones, BorderLayout.SOUTH);
        panel.add(centro, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelResumen() {
        JPanel panel = panelSeccion();
        panel.add(tituloSeccion("Caja y resumen", "Detalle de las atenciones y recaudación acumulada."),
                BorderLayout.NORTH);
        JPanel banner = new JPanel(new BorderLayout());
        banner.setBackground(DURAZNO);
        banner.setBorder(BorderFactory.createEmptyBorder(17, 20, 17, 20));
        JLabel mensaje = new JLabel("Las vacunas cuestan $12.00 cada una · el descuento aplica solo a la consulta.");
        mensaje.setFont(new Font("SansSerif", Font.PLAIN, 13));
        mensaje.setForeground(TINTA);
        banner.add(mensaje, BorderLayout.CENTER);
        resumenTabla = crearTabla(resumenModelo);
        JButton actualizar = boton("Actualizar resumen", VERDE, Color.WHITE);
        actualizar.addActionListener(evento -> actualizarResumen());
        JPanel centro = panelTransparente(new BorderLayout(0, 14));
        centro.add(banner, BorderLayout.NORTH);
        centro.add(new JScrollPane(resumenTabla), BorderLayout.CENTER);
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        acciones.setOpaque(false);
        acciones.add(actualizar);
        centro.add(acciones, BorderLayout.SOUTH);
        panel.add(centro, BorderLayout.CENTER);
        return panel;
    }

    private JPanel panelSeccion() {
        JPanel panel = new JPanel(new BorderLayout(0, 18));
        panel.setBackground(FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 8, 8, 8));
        return panel;
    }

    private JPanel tituloSeccion(String titulo, String descripcion) {
        JPanel cabecera = panelTransparente(new GridLayout(2, 1, 0, 5));
        JLabel nombre = new JLabel(titulo);
        nombre.setFont(new Font("SansSerif", Font.BOLD, 21));
        nombre.setForeground(TINTA);
        JLabel ayuda = new JLabel(descripcion);
        ayuda.setFont(new Font("SansSerif", Font.PLAIN, 13));
        ayuda.setForeground(new Color(110, 119, 108));
        cabecera.add(nombre);
        cabecera.add(ayuda);
        return cabecera;
    }

    private void guardarPaciente() {
        try {
            int anios = Integer.parseInt(campoEdad.getText().trim());
            double kilos = Double.parseDouble(campoPeso.getText().trim().replace(',', '.'));
            if (anios < 0 || !Double.isFinite(kilos) || kilos <= 0
                    || campoNombre.getText().trim().isEmpty() || campoDueno.getText().trim().isEmpty()
                    || campoTelefono.getText().trim().isEmpty()) {
                mostrarMensaje(mensajeRegistro,
                        "Complete todos los campos. La edad debe ser no negativa y el peso mayor que cero.",
                        true);
                return;
            }

            int ficha = clinica.siguienteNumeroFicha();
            Animal paciente;
            switch (campoEspecie.getSelectedIndex()) {
                case 0:
                    paciente = new Perro(ficha, campoNombre.getText(), anios, kilos,
                            campoDueno.getText(), campoTelefono.getText());
                    break;
                case 1:
                    paciente = new Gato(ficha, campoNombre.getText(), anios, kilos,
                            campoDueno.getText(), campoTelefono.getText());
                    break;
                default:
                    paciente = new Conejo(ficha, campoNombre.getText(), anios, kilos,
                            campoDueno.getText(), campoTelefono.getText());
            }
            clinica.registrarPaciente(paciente);
            actualizarDatos();
            limpiarCamposRegistro();
            mostrarMensaje(mensajeRegistro, "Paciente registrado correctamente con ficha " + ficha + ".", false);
        } catch (NumberFormatException e) {
            mostrarMensaje(mensajeRegistro, "La edad y el peso deben ser números válidos.", true);
        } catch (IllegalArgumentException e) {
            mostrarMensaje(mensajeRegistro, e.getMessage(), true);
        }
    }

    private JTextField campoTexto() {
        JTextField campo = new JTextField();
        campo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campo.setPreferredSize(new Dimension(180, 34));
        return campo;
    }

    private void agregarCampo(JPanel formulario, String etiqueta, java.awt.Component campo) {
        JLabel label = new JLabel(etiqueta);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(TINTA);
        formulario.add(label);
        formulario.add(campo);
    }

    private JLabel etiquetaEstado() {
        JLabel label = new JLabel(" ", SwingConstants.LEFT);
        label.setFont(new Font("SansSerif", Font.PLAIN, 13));
        label.setForeground(VERDE);
        label.setBorder(BorderFactory.createEmptyBorder(8, 4, 8, 4));
        return label;
    }

    private void mostrarMensaje(JLabel etiqueta, String mensaje, boolean error) {
        etiqueta.setText("<html><div style='width:620px'>" + escaparHtml(mensaje) + "</div></html>");
        etiqueta.setForeground(error ? new Color(169, 66, 57) : VERDE);
    }

    private String escaparHtml(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private void limpiarRegistro() {
        limpiarCamposRegistro();
        mostrarMensaje(mensajeRegistro, "Formulario limpio.", false);
    }

    private void limpiarCamposRegistro() {
        campoNombre.setText("");
        campoEspecie.setSelectedIndex(0);
        campoEdad.setText("");
        campoPeso.setText("");
        campoDueno.setText("");
        campoTelefono.setText("");
    }

    private void filtrarPacientes(String criterio) {
        String texto = criterio.trim().toLowerCase();
        ArrayList<Animal> resultado = new ArrayList<>();
        for (Animal paciente : clinica.getPacientes()) {
            if (texto.isEmpty()
                    || paciente.getNombre().toLowerCase().contains(texto)
                    || paciente.getNombreDueno().toLowerCase().contains(texto)) {
                resultado.add(paciente);
            }
        }
        actualizarPacientes(resultado);
        String mensaje = resultado.isEmpty()
                ? "No se encontraron pacientes con ese nombre."
                : "Resultados encontrados: " + resultado.size() + ".";
        mostrarMensaje(mensajeBusqueda, mensaje, resultado.isEmpty());
    }

    private void registrarAtencion() {
        ArrayList<Integer> disponibles = clinica.getTurnosDisponibles();
        if (disponibles.isEmpty()) {
            mostrarMensaje(resultadoAtencion, "No quedan turnos disponibles.", true);
            return;
        }
        ArrayList<Animal> pacientes = clinica.getPacientes();
        if (pacientes.isEmpty() || campoTurno.getSelectedIndex() < 0
                || campoPacienteAtencion.getSelectedIndex() < 0) {
            mostrarMensaje(resultadoAtencion, "Registre un paciente y seleccione un turno disponible.", true);
            return;
        }

        int indiceTurno = disponibles.get(campoTurno.getSelectedIndex());
        Animal animal = pacientes.get(campoPacienteAtencion.getSelectedIndex());
        int cantidadVacunas = (Integer) campoVacunas.getValue();
        Atencion atencion = clinica.registrarAtencion(indiceTurno, animal, cantidadVacunas);
        if (atencion == null) {
            mostrarMensaje(resultadoAtencion,
                    "No se pudo asignar el turno. Actualice la agenda e inténtelo de nuevo.", true);
            return;
        }

        DetalleCobro cobro = atencion.getCobro();
        String detalle = String.format("<html><div style='line-height:1.6'>Atención registrada para <b>%s</b> a las %s.<br><br>"
                + "Consulta: $%.2f<br>Vacunas (%d): $%.2f<br><b>Total: $%.2f</b></div></html>",
                escaparHtml(animal.getNombre()), Agenda.horaDelTurno(indiceTurno),
                cobro.getValorConsulta(), cantidadVacunas, cobro.getValorVacunas(), cobro.getTotal());
        actualizarDatos();
        resultadoAtencion.setText(detalle);
        resultadoAtencion.setForeground(VERDE);
    }

    private void actualizarDatos() {
        actualizarPacientes(clinica.getPacientes());
        actualizarAgenda();
        actualizarResumen();
        actualizarOpcionesAtencion();
        actualizarTarjetasInicio();
        estadoTurnos.setText("  Turnos disponibles: " + clinica.getTurnosDisponibles().size()
                + " de " + Agenda.CANTIDAD_TURNOS + "     ·     Horario de atención: 09:00–16:00  ");
    }

    private void actualizarOpcionesAtencion() {
        if (campoTurno == null || campoPacienteAtencion == null) {
            return;
        }
        campoTurno.removeAllItems();
        for (int turno : clinica.getTurnosDisponibles()) {
            campoTurno.addItem(Agenda.horaDelTurno(turno));
        }
        campoPacienteAtencion.removeAllItems();
        for (Animal paciente : clinica.getPacientes()) {
            campoPacienteAtencion.addItem(paciente.getNumeroFicha() + " · " + paciente.getNombre()
                    + " (" + paciente.getEspecie() + ")");
        }
    }

    private void actualizarPacientes(ArrayList<Animal> pacientes) {
        if (pacientesModelo == null) {
            return;
        }
        pacientesModelo.setRowCount(0);
        for (Animal paciente : pacientes) {
            pacientesModelo.addRow(new Object[]{
                paciente.getNumeroFicha(), paciente.getNombre(), paciente.getEspecie(),
                paciente.getEdad(), String.format("%.2f", paciente.getPeso()),
                paciente.getNombreDueno(), paciente.getTelefonoDueno()
            });
        }
    }

    private void actualizarAgenda() {
        if (agendaModelo == null) {
            return;
        }
        agendaModelo.setRowCount(0);
        ArrayList<Integer> disponibles = clinica.getTurnosDisponibles();
        for (int turno = 0; turno < Agenda.CANTIDAD_TURNOS; turno++) {
            String hora = Agenda.horaDelTurno(turno);
            if (disponibles.contains(turno)) {
                agendaModelo.addRow(new Object[]{hora, "Disponible", "—", "—"});
            } else {
                Animal paciente = buscarPacienteEnTurno(turno);
                agendaModelo.addRow(new Object[]{hora, "Ocupado",
                    paciente == null ? "Atención registrada" : paciente.getNombre(),
                    paciente == null ? "—" : paciente.getNombreDueno()});
            }
        }
    }

    private Animal buscarPacienteEnTurno(int turno) {
        for (Atencion atencion : clinica.getAtenciones()) {
            if (atencion != null && atencion.getIndiceTurno() == turno) {
                return atencion.getPaciente();
            }
        }
        return null;
    }

    private void actualizarResumen() {
        if (resumenModelo == null) {
            return;
        }
        ResumenDiario resumen = clinica.getResumenDiario();
        resumenModelo.setRowCount(0);
        resumenModelo.addRow(new Object[]{"Recaudación total", String.format("$%.2f", resumen.getRecaudacionTotal())});
        resumenModelo.addRow(new Object[]{"Atenciones realizadas", resumen.getTotalAtenciones()});
        resumenModelo.addRow(new Object[]{"Perros atendidos", resumen.getPerros()});
        resumenModelo.addRow(new Object[]{"Gatos atendidos", resumen.getGatos()});
        resumenModelo.addRow(new Object[]{"Conejos atendidos", resumen.getConejos()});
        resumenModelo.addRow(new Object[]{"Vacunas aplicadas", resumen.getVacunasAplicadas()});
    }

    private void actualizarTarjetasInicio() {
        if (pestanas.getTabCount() == 0) {
            return;
        }
        pestanas.setComponentAt(0, crearInicio());
    }

    private JTable crearTabla(DefaultTableModel modelo) {
        JTable tabla = new JTable(modelo);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabla.setForeground(TINTA);
        tabla.setBackground(Color.WHITE);
        tabla.setRowHeight(32);
        tabla.setShowVerticalLines(false);
        tabla.setGridColor(new Color(239, 239, 233));
        tabla.setSelectionBackground(VERDE_CLARO);
        tabla.setSelectionForeground(TINTA);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tabla.getTableHeader().setForeground(TINTA);
        tabla.getTableHeader().setBackground(new Color(241, 243, 237));
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 36));
        return tabla;
    }

    private JButton boton(String texto, Color fondo, Color textoColor) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 12));
        boton.setForeground(textoColor);
        boton.setBackground(fondo);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(fondo == Color.WHITE ? BORDE : fondo),
                BorderFactory.createEmptyBorder(9, 13, 9, 13)));
        boton.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        return boton;
    }

    private JPanel panelTransparente(java.awt.LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setOpaque(false);
        return panel;
    }

    private static DefaultTableModel modeloNoEditable(String... columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

}
