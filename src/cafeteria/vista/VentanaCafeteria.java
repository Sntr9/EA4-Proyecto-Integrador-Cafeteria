package cafeteria.vista;

import cafeteria.descuento.ResultadoDescuento;
import cafeteria.descuento.ServicioDescuentos;
import cafeteria.modelo.CatalogoPorDefecto;
import cafeteria.modelo.Pedido;
import cafeteria.modelo.Producto;
import cafeteria.persistencia.ConexionBD;
import cafeteria.persistencia.EstadoConexion;
import cafeteria.persistencia.PersistenciaException;
import cafeteria.persistencia.ProductoDAO;
import cafeteria.persistencia.RepositorioPedidos;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Ventana principal (vista). Solo se encarga de leer lo que escribe el
 * usuario y mostrar resultados; el cálculo lo hace ServicioDescuentos.
 */
public class VentanaCafeteria extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color COLOR_CAFE = new Color(0x6F, 0x4E, 0x37);
    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final Color COLOR_OK = new Color(0x2E, 0x7D, 0x32);
    private static final Color COLOR_ERROR = new Color(0xC6, 0x28, 0x28);

    private final ServicioDescuentos servicio;
    private final ConexionBD conexion;
    private final ProductoDAO productoDAO;
    private final List<RepositorioPedidos> repositorios;
    private final List<RepositorioPedidos> repositoriosActivos = new ArrayList<>();
    private final Pedido pedido = new Pedido();

    private final JLabel etiquetaEstadoBD = new JLabel("BD: verificando...");

    private final JComboBox<Producto> comboProductos = new JComboBox<>();
    private final JButton botonAgregar = new JButton("Agregar al pedido");
    private final JLabel etiquetaPedido = new JLabel("Pedido vacío");
    private final JTextField campoMonto = new JTextField(12);
    private final JButton botonCalcular = new JButton("Calcular Descuento");
    private final JButton botonNuevo = new JButton("Nuevo pedido");
    private final JTextArea areaResultado = new JTextArea(14, 62);

    public VentanaCafeteria(ServicioDescuentos servicio, ConexionBD conexion,
                            ProductoDAO productoDAO, List<RepositorioPedidos> repositorios) {
        super("Cafetería IU Digital - Gestión de descuentos");
        this.servicio = servicio;
        this.conexion = conexion;
        this.productoDAO = productoDAO;
        this.repositorios = repositorios;
        construirInterfaz();
        registrarEventos();
        iniciar();
    }

    /**
     * Lo que pasa al abrir la aplicación: probar la conexión, cargar el
     * catálogo y preparar los lugares donde se guardan los pedidos.
     */
    private void iniciar() {
        mostrarMensaje("Iniciando aplicación. Intentando conexión con la base de datos...");
        EstadoConexion estado = conexion.probarConexion();
        mostrarMensaje(estado.getMensaje());

        etiquetaEstadoBD.setText(estado.isExitosa() ? "BD: conectada" : "BD: sin conexión");
        etiquetaEstadoBD.setForeground(estado.isExitosa() ? COLOR_OK : COLOR_ERROR);

        List<Producto> catalogo = CatalogoPorDefecto.productos();
        if (estado.isExitosa()) {
            try {
                productoDAO.prepararTabla();
                catalogo = productoDAO.listar();
                mostrarMensaje("Catálogo leído desde la tabla productos: " + catalogo.size() + " productos");
            } catch (PersistenciaException ex) {
                mostrarMensaje(ex.getMessage() + ". Se usará el catálogo local.");
            }
        } else {
            mostrarMensaje("Se usará el catálogo local mientras no haya base de datos.");
        }
        catalogo.forEach(comboProductos::addItem);

        for (RepositorioPedidos repo : repositorios) {
            try {
                repo.preparar();
                repositoriosActivos.add(repo);
            } catch (PersistenciaException ex) {
                mostrarMensaje(repo.getNombre() + " no disponible: " + ex.getMessage());
            }
        }
        mostrarMensaje("Listo. Escriba el monto total o agregue productos y pulse \"Calcular Descuento\".");
    }

    private void construirInterfaz() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(14, 16, 14, 16));

        // Encabezado
        JPanel encabezado = new JPanel(new BorderLayout());
        JLabel titulo = new JLabel("Calculadora de descuentos de la cafetería");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 18f));
        titulo.setForeground(COLOR_CAFE);
        JLabel reglas = new JLabel("Reglas activas: " + nombresDeReglas());
        reglas.setFont(reglas.getFont().deriveFont(Font.PLAIN, 12f));
        etiquetaEstadoBD.setFont(etiquetaEstadoBD.getFont().deriveFont(Font.BOLD, 12f));
        encabezado.add(titulo, BorderLayout.NORTH);
        encabezado.add(reglas, BorderLayout.SOUTH);
        encabezado.add(etiquetaEstadoBD, BorderLayout.EAST);
        panelPrincipal.add(encabezado, BorderLayout.NORTH);

        // Formulario del pedido
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createTitledBorder("Pedido"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 8, 6, 8);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        c.gridy = 0;
        formulario.add(new JLabel("Producto:"), c);
        c.gridx = 1;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        comboProductos.setPreferredSize(new Dimension(360, 26));
        formulario.add(comboProductos, c);
        c.gridx = 3;
        c.gridwidth = 1;
        c.fill = GridBagConstraints.NONE;
        formulario.add(botonAgregar, c);

        c.gridx = 1;
        c.gridy = 1;
        c.gridwidth = 3;
        etiquetaPedido.setForeground(Color.DARK_GRAY);
        formulario.add(etiquetaPedido, c);

        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 1;
        formulario.add(new JLabel("Monto total ($):"), c);
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        campoMonto.setFont(campoMonto.getFont().deriveFont(15f));
        campoMonto.setMinimumSize(campoMonto.getPreferredSize());
        formulario.add(campoMonto, c);
        c.fill = GridBagConstraints.NONE;
        c.gridx = 2;
        botonCalcular.setFont(botonCalcular.getFont().deriveFont(Font.BOLD));
        formulario.add(botonCalcular, c);
        c.gridx = 3;
        formulario.add(botonNuevo, c);

        panelPrincipal.add(formulario, BorderLayout.CENTER);

        // Área de resultados y mensajes
        areaResultado.setEditable(false);
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);
        areaResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        areaResultado.setMargin(new Insets(6, 8, 6, 8));
        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultado y mensajes del sistema"));
        panelPrincipal.add(scroll, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
        pack();
        setLocationRelativeTo(null);
    }

    private void registrarEventos() {
        botonAgregar.addActionListener(e -> agregarProducto());
        // ActionListener del botón principal: leer monto -> aplicar lambda -> mostrar
        botonCalcular.addActionListener(e -> calcularDescuento());
        campoMonto.addActionListener(e -> calcularDescuento()); // Enter en el campo
        botonNuevo.addActionListener(e -> nuevoPedido());
    }

    private void agregarProducto() {
        Producto seleccionado = (Producto) comboProductos.getSelectedItem();
        if (seleccionado == null) {
            return;
        }
        pedido.agregar(seleccionado);
        campoMonto.setText(String.format(Locale.US, "%.2f", pedido.getSubtotal()));
        etiquetaPedido.setText(pedido.cantidad() + " producto(s): último agregado " + seleccionado.getNombre());
        mostrarMensaje("Agregado " + seleccionado.describir());
    }

    private void calcularDescuento() {
        // 1. Obtener el monto del JTextField
        String texto = campoMonto.getText().trim().replace(',', '.');
        if (texto.isEmpty()) {
            mostrarMensaje("Escriba un monto o agregue productos antes de calcular.");
            return;
        }
        try {
            double monto = Double.parseDouble(texto);

            // 2. Aplicar la lógica (lambda dentro de las reglas de descuento)
            ResultadoDescuento resultado = servicio.calcular(monto);

            // 3. Mostrar el monto final en la GUI
            mostrarResultado(resultado);
            guardarPedido(resultado);
        } catch (NumberFormatException ex) {
            mostrarMensaje("\"" + campoMonto.getText() + "\" no es un monto válido. Use solo números, por ejemplo 12.50");
        } catch (IllegalArgumentException ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    private void mostrarResultado(ResultadoDescuento r) {
        areaResultado.append(String.format(Locale.US,
                "------------------------------------------------%n"
                        + "Monto ingresado : $%10.2f%n"
                        + "Regla aplicada  : %s%n"
                        + "Descuento       : $%10.2f  (%.0f %%)%n"
                        + "TOTAL A PAGAR   : $%10.2f%n"
                        + "------------------------------------------------%n",
                r.getMontoInicial(), r.getReglaAplicada(), r.getDescuento(),
                r.getPorcentajeAplicado(), r.getTotalFinal()));
        desplazarAlFinal();
    }

    /** Guarda el cálculo en cada repositorio disponible; un fallo no detiene a los demás. */
    private void guardarPedido(ResultadoDescuento resultado) {
        if (repositoriosActivos.isEmpty()) {
            mostrarMensaje("El pedido no se guardó: no hay almacenamiento disponible.");
            return;
        }
        List<String> guardados = new ArrayList<>();
        for (RepositorioPedidos repo : repositoriosActivos) {
            try {
                repo.guardar(resultado);
                guardados.add(repo.getNombre());
            } catch (PersistenciaException ex) {
                mostrarMensaje(ex.getMessage());
            }
        }
        if (!guardados.isEmpty()) {
            mostrarMensaje("Pedido guardado en " + String.join(" y ", guardados));
        }
    }

    private void nuevoPedido() {
        pedido.limpiar();
        campoMonto.setText("");
        etiquetaPedido.setText("Pedido vacío");
        mostrarMensaje("Se inició un pedido nuevo.");
        campoMonto.requestFocusInWindow();
    }

    /** Escribe una línea con la hora en el JTextArea. */
    public final void mostrarMensaje(String mensaje) {
        areaResultado.append("[" + LocalTime.now().format(HORA) + "] " + mensaje + System.lineSeparator());
        desplazarAlFinal();
    }

    private void desplazarAlFinal() {
        areaResultado.setCaretPosition(areaResultado.getDocument().getLength());
    }

    private String nombresDeReglas() {
        StringBuilder sb = new StringBuilder();
        servicio.getReglas().forEach(r -> {
            if (sb.length() > 0) {
                sb.append("  |  ");
            }
            sb.append(r.getNombre());
        });
        return sb.length() == 0 ? "ninguna" : sb.toString();
    }
}
