package gui;

import modelo.Avion;
import modelo.GestorAviones;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;

/*
 * Clase que construye y maneja la ventana principal del programa.
 * Usa la biblioteca Swing de Java para crear la interfaz grafica.
 * Se comunica con GestorAviones para ejecutar la logica del sistema.
 */
public class VentanaPrincipal extends JFrame {

    // Objeto que contiene toda la logica del negocio
    private GestorAviones gestor;

    // Guarda cuantos aviones se van a manejar en la sesion actual
    private int cantidadAviones = 0;

    // --- Componentes de la interfaz ---

    // Campo donde el usuario escribe cuantos aviones quiere registrar
    private JTextField txtCantidadAviones;

    // Boton para confirmar la cantidad de aviones e inicializar la tabla
    private JButton btnConfigurar;

    // Panel donde se ubica la tabla de ingreso de ventas
    private JPanel panelIngreso;

    // Area de texto donde se muestran los resultados de cada operacion
    private JTextArea txtResultados;

    // Tabla donde el usuario ingresa las ventas por dia de cada avion
    private JTable tablaVentas;

    // Modelo de datos que controla el contenido de la tabla
    private DefaultTableModel modeloTabla;

    // Botones de acciones principales
    private JButton btnGuardarVentas;    // guarda los datos de la tabla en los objetos
    private JButton btnMayorGanancia;   // muestra el avion con mas ventas en la semana
    private JButton btnMenorGanancia;   // muestra el avion con menos ventas en la semana
    private JButton btnDiasMayorVenta;  // muestra el dia de mayor venta de cada avion
    private JButton btnAumentarVentas;  // aplica el aumento del 20% a ventas bajas
    private JButton btnReporteGeneral;  // muestra la tabla completa de ventas
    private JButton btnReiniciar;       // limpia todo y reinicia el sistema


    public VentanaPrincipal() {
        gestor = new GestorAviones();
        inicializarUI();
    }

    /*
     * Metodo que construye todos los elementos visuales de la ventana:
     * panel de titulo, panel izquierdo de configuracion y acciones,
     * panel central con la tabla, y panel inferior de resultados.
     */
    private void inicializarUI() {
        setTitle("Sistema de Ventas de Aviones");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 750);
        setLocationRelativeTo(null); // centra la ventana en la pantalla
        setLayout(new BorderLayout(10, 10));

        // Paleta de colores de la aplicacion
        Color colorPrimario   = new Color(25, 55, 109);
        Color colorSecundario = new Color(52, 152, 219);
        Color colorFondo      = new Color(236, 240, 245);

        getContentPane().setBackground(colorFondo);

        // --- PANEL SUPERIOR: titulo de la aplicación ---
        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(colorPrimario);
        panelTitulo.setPreferredSize(new Dimension(0, 60));
        JLabel lblTitulo = new JLabel("SISTEMA DE VENTAS DE AVIONES", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);
        panelTitulo.add(lblTitulo);
        add(panelTitulo, BorderLayout.NORTH);

        // --- PANEL IZQUIERDO: configuración del sistema y botones de reportes ---
        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setLayout(new BoxLayout(panelIzquierdo, BoxLayout.Y_AXIS));
        panelIzquierdo.setBackground(colorFondo);
        panelIzquierdo.setBorder(new EmptyBorder(10, 10, 10, 5));
        panelIzquierdo.setPreferredSize(new Dimension(220, 0));

        // Sección para ingresar la cantidad de aviones
        JPanel panelConfig = crearPanelBorde("Configuración", colorPrimario);
        panelConfig.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel lblCantidad = new JLabel("Numero de aviones (M):");
        lblCantidad.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        panelConfig.add(lblCantidad, gbc);

        gbc.gridy = 1;
        txtCantidadAviones = new JTextField("3");
        txtCantidadAviones.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCantidadAviones.setHorizontalAlignment(JTextField.CENTER);
        panelConfig.add(txtCantidadAviones, gbc);

        gbc.gridy = 2;
        btnConfigurar = crearBoton("Configurar", colorSecundario);
        panelConfig.add(btnConfigurar, gbc);

        panelIzquierdo.add(panelConfig);
        panelIzquierdo.add(Box.createVerticalStrut(10)); // espacio entre secciones

        // Seccion de botones para ejecutar las funciones del sistema
        JPanel panelAcciones = crearPanelBorde("Reportes", colorPrimario);
        panelAcciones.setLayout(new GridLayout(6, 1, 5, 8));

        btnMayorGanancia  = crearBoton("Mayor Ganancia",      new Color(39, 174, 96));
        btnMenorGanancia  = crearBoton("Menor Ganancia",      new Color(192, 57, 43));
        btnDiasMayorVenta = crearBoton("Dias Mayor Venta",    new Color(142, 68, 173));
        btnAumentarVentas = crearBoton("Aumentar Ventas 20%", new Color(211, 84, 0));
        btnReporteGeneral = crearBoton("Reporte General",     colorPrimario);
        btnReiniciar      = crearBoton("Reiniciar",           new Color(127, 140, 141));

        panelAcciones.add(btnMayorGanancia);
        panelAcciones.add(btnMenorGanancia);
        panelAcciones.add(btnDiasMayorVenta);
        panelAcciones.add(btnAumentarVentas);
        panelAcciones.add(btnReporteGeneral);
        panelAcciones.add(btnReiniciar);

        panelIzquierdo.add(panelAcciones);

        // Los botones de accion quedan deshabilitados hasta que se guarden las ventas
        deshabilitarBotonesAccion();

        add(panelIzquierdo, BorderLayout.WEST);

        // --- PANEL CENTRAL: tabla donde se ingresan las ventas ---
        JPanel panelCentral = new JPanel(new BorderLayout(5, 5));
        panelCentral.setBackground(colorFondo);
        panelCentral.setBorder(new EmptyBorder(10, 5, 5, 5));

        panelIngreso = crearPanelBorde("Ingreso de Ventas", colorPrimario);
        panelIngreso.setLayout(new BorderLayout());

        // Definicion de columnas: nombre del avion + 7 dias de la semana
        String[] columnas = {"Avion", "Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};

        // Modelo personalizado que define el tipo de dato de cada columna
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public Class<?> getColumnClass(int col) {
                // La primera columna es texto (nombre), las demas son numeros
                return col == 0 ? String.class : Double.class;
            }
        };

        tablaVentas = new JTable(modeloTabla);
        tablaVentas.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaVentas.setRowHeight(30);
        tablaVentas.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tablaVentas.getTableHeader().setBackground(colorPrimario);
        tablaVentas.getTableHeader().setForeground(Color.WHITE);
        tablaVentas.setSelectionBackground(new Color(174, 214, 241));
        tablaVentas.setGridColor(new Color(189, 195, 199));

        // La columna del nombre del avion no debe ser editable por el usuario
        tablaVentas.getColumnModel().getColumn(0).setPreferredWidth(120);
        tablaVentas.getColumnModel().getColumn(0).setCellEditor(null);

        JScrollPane scrollTabla = new JScrollPane(tablaVentas);
        scrollTabla.setBorder(BorderFactory.createEmptyBorder());
        panelIngreso.add(scrollTabla, BorderLayout.CENTER);

        // Boton para guardar los datos ingresados en la tabla
        JPanel panelBotonGuardar = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBotonGuardar.setOpaque(false);
        btnGuardarVentas = crearBoton("Guardar Ventas", colorSecundario);
        btnGuardarVentas.setEnabled(false); // se habilita despues de configurar
        panelBotonGuardar.add(btnGuardarVentas);
        panelIngreso.add(panelBotonGuardar, BorderLayout.SOUTH);

        panelCentral.add(panelIngreso, BorderLayout.CENTER);
        add(panelCentral, BorderLayout.CENTER);

        // --- PANEL INFERIOR: area donde se muestran los resultados de las funciones ---
        JPanel panelResultados = crearPanelBorde("Resultados", colorPrimario);
        panelResultados.setLayout(new BorderLayout());
        panelResultados.setPreferredSize(new Dimension(0, 220));

        txtResultados = new JTextArea();
        txtResultados.setFont(new Font("Consolas", Font.PLAIN, 12));
        txtResultados.setEditable(false); // solo lectura, el usuario no puede escribir aqui
        txtResultados.setBackground(new Color(248, 249, 250));
        txtResultados.setText("  Bienvenido al Sistema de Ventas de Aviones.\n  Configure el numero de aviones y complete la tabla para comenzar.");

        JScrollPane scrollResultados = new JScrollPane(txtResultados);
        scrollResultados.setBorder(BorderFactory.createEmptyBorder());
        panelResultados.add(scrollResultados, BorderLayout.CENTER);

        add(panelResultados, BorderLayout.SOUTH);

        // --- ASIGNACION DE EVENTOS A LOS BOTONES ---
        btnConfigurar.addActionListener(e -> configurarSistema());
        btnGuardarVentas.addActionListener(e -> guardarVentas());
        btnMayorGanancia.addActionListener(e -> mostrarMayorGanancia());
        btnMenorGanancia.addActionListener(e -> mostrarMenorGanancia());
        btnDiasMayorVenta.addActionListener(e -> mostrarDiasMayorVenta());
        btnAumentarVentas.addActionListener(e -> aumentarVentas());
        btnReporteGeneral.addActionListener(e -> mostrarReporteGeneral());
        btnReiniciar.addActionListener(e -> reiniciar());
    }

    // ===================================================================
    // METODOS QUE EJECUTAN LAS FUNCIONES DEL SISTEMA
    // ===================================================================

    /*
     * Lee la cantidad de aviones ingresada, solicita el nombre de cada uno
     * mediante ventanas emergentes, los registra en el gestor y llena
     * la tabla con una fila por avion (ventas iniciales en cero).
     */
    private void configurarSistema() {
        try {
            cantidadAviones = Integer.parseInt(txtCantidadAviones.getText().trim());

            if (cantidadAviones <= 0 || cantidadAviones > 20) {
                JOptionPane.showMessageDialog(this, "Ingrese un numero entre 1 y 20.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Limpiar datos previos antes de una nueva configuracion
            gestor.limpiar();
            modeloTabla.setRowCount(0);

            // Registrar cada avion y crear su fila en la tabla
            for (int i = 0; i < cantidadAviones; i++) {
                String nombre = JOptionPane.showInputDialog(this,
                        "Nombre del avion " + (i + 1) + ":",
                        "Configurar Avion", JOptionPane.QUESTION_MESSAGE);

                // Si el usuario no escribe nada, se asigna un nombre por defecto
                if (nombre == null || nombre.trim().isEmpty()) {
                    nombre = "Avion " + (i + 1);
                }

                gestor.agregarAvion(nombre.trim());

                // Fila con nombre en la primera columna y ceros en las demas
                Object[] fila = new Object[8];
                fila[0] = nombre.trim();
                for (int j = 1; j <= 7; j++) fila[j] = 0.0;
                modeloTabla.addRow(fila);
            }

            btnGuardarVentas.setEnabled(true);
            txtResultados.setText("  Sistema configurado con " + cantidadAviones + " avion(es).\n  Complete las ventas en la tabla y presione 'Guardar Ventas'.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un numero valido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /*
     * Funcion: almacenar ventas de cada avion en la matriz.
     * Lee cada celda de la tabla y llama a almacenarVentas() del gestor
     * para guardar los datos en los objetos Avion.
     * Valida que no haya valores negativos ni celdas vacias.
     */
    private void guardarVentas() {
        try {
            for (int i = 0; i < cantidadAviones; i++) {
                double[] ventas = new double[7];

                for (int j = 0; j < 7; j++) {
                    Object val = modeloTabla.getValueAt(i, j + 1);
                    ventas[j] = val == null ? 0.0 : Double.parseDouble(val.toString());

                    if (ventas[j] < 0) {
                        JOptionPane.showMessageDialog(this,
                                "Las ventas no pueden ser negativas. Fila: " + (i + 1) + ", Dia: " + (j + 1),
                                "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }

                // Guarda las ventas del avion i en el gestor (funcion almacenarVentas)
                gestor.almacenarVentas(i, ventas);
            }

            // Con las ventas guardadas se habilitan los botones de reportes
            habilitarBotonesAccion();
            txtResultados.setText("  Ventas guardadas correctamente.\n  Ahora puede usar los reportes del panel izquierdo.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Asegurese de que todos los valores sean numeros validos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /*
     * Llama al gestor para obtener el avion con mayor ganancia semanal
     * y muestra su nombre, total y detalle por dia en el area de resultados.
     */
    private void mostrarMayorGanancia() {
        Avion avion = gestor.avionMayorGanancia();
        if (avion == null) return;

        StringBuilder sb = new StringBuilder();
        sb.append("=== AVION CON MAYOR GANANCIA EN LA SEMANA ===\n\n");
        sb.append(String.format("  Avion: %s%n", avion.getNombre()));
        sb.append(String.format("  Total semana: $%.2f%n", avion.getTotalSemana()));
        sb.append(String.format("  Promedio diario: $%.2f%n%n", avion.getPromedioDiario()));
        sb.append("  Detalle por dia:\n");
        for (int i = 0; i < 7; i++) {
            sb.append(String.format("    %-12s: $%.2f%n", Avion.DIAS[i], avion.getVentaDia(i)));
        }

        txtResultados.setText(sb.toString());
    }

    /*
     * Llama al gestor para obtener el avion con menor ganancia semanal
     * y muestra su nombre, total y detalle por dia en el area de resultados.
     */
    private void mostrarMenorGanancia() {
        Avion avion = gestor.avionMenorGanancia();
        if (avion == null) return;

        StringBuilder sb = new StringBuilder();
        sb.append("=== AVION CON MENOR GANANCIA EN LA SEMANA ===\n\n");
        sb.append(String.format("  Avion: %s%n", avion.getNombre()));
        sb.append(String.format("  Total semana: $%.2f%n", avion.getTotalSemana()));
        sb.append(String.format("  Promedio diario: $%.2f%n%n", avion.getPromedioDiario()));
        sb.append("  Detalle por dia:\n");
        for (int i = 0; i < 7; i++) {
            sb.append(String.format("    %-12s: $%.2f%n", Avion.DIAS[i], avion.getVentaDia(i)));
        }

        txtResultados.setText(sb.toString());
    }

    /*
     * Llama al gestor para obtener el reporte que indica, por cada avion,
     * cual fue el dia de la semana con mayor venta.
     */
    private void mostrarDiasMayorVenta() {
        txtResultados.setText(gestor.reporteDiasMayorVenta());
    }

    /*
     * Procedimiento: pide confirmacion al usuario y luego llama al gestor
     * para aumentar en un 20% las ventas que esten por debajo del promedio
     * diario de cada avion. Luego actualiza la tabla para reflejar los cambios.
     */
    private void aumentarVentas() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Desea aumentar en un 20% las ventas por debajo del promedio diario de cada avion?\nEsta accion modificara los datos actuales.",
                "Confirmar", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            String resultado = gestor.aumentarVentasBajas();
            actualizarTablaDesdeGestor(); // sincroniza la tabla con los nuevos valores
            txtResultados.setText(resultado);
        }
    }

    /*
     * Muestra en el area de resultados un reporte completo con todos
     * los aviones, sus ventas por dia y el total de la semana.
     */
    private void mostrarReporteGeneral() {
        txtResultados.setText(gestor.reporteGeneral());
    }

    /*
     * Limpia todos los datos del gestor, vacia la tabla y restablece
     * la interfaz a su estado inicial.
     */
    private void reiniciar() {
        gestor.limpiar();
        modeloTabla.setRowCount(0);
        cantidadAviones = 0;
        txtCantidadAviones.setText("3");
        btnGuardarVentas.setEnabled(false);
        deshabilitarBotonesAccion();
        txtResultados.setText("  Sistema reiniciado. Configure el numero de aviones para comenzar.");
    }

    /*
     * Despues de aplicar el aumento del 20%, este metodo recorre los objetos
     * Avion del gestor y actualiza cada celda de la tabla con los nuevos valores.
     */
    private void actualizarTablaDesdeGestor() {
        for (int i = 0; i < gestor.getCantidad(); i++) {
            Avion a = gestor.getAviones().get(i);
            for (int j = 0; j < 7; j++) {
                modeloTabla.setValueAt(a.getVentaDia(j), i, j + 1);
            }
        }
    }

    // ===================================================================
    // METODOS AUXILIARES DE LA INTERFAZ
    // ===================================================================

    /*
     * Crea un boton con el estilo visual estandar de la aplicacion.
     * Recibe el texto a mostrar y el color de fondo.
     */
    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(8, 12, 8, 12));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }

    /*
     * Crea un JPanel con un borde con titulo y color personalizados,
     * usando el estilo estandar de la aplicacion.
     */
    private JPanel crearPanelBorde(String titulo, Color colorTitulo) {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(colorTitulo, 2),
                titulo,
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                colorTitulo);
        panel.setBorder(border);
        return panel;
    }

    // Habilita todos los botones de reportes una vez que las ventas han sido guardadas
    private void habilitarBotonesAccion() {
        btnMayorGanancia.setEnabled(true);
        btnMenorGanancia.setEnabled(true);
        btnDiasMayorVenta.setEnabled(true);
        btnAumentarVentas.setEnabled(true);
        btnReporteGeneral.setEnabled(true);
        btnReiniciar.setEnabled(true);
    }

    // Deshabilita los botones de reportes para evitar que se usen sin datos cargados
    private void deshabilitarBotonesAccion() {
        btnMayorGanancia.setEnabled(false);
        btnMenorGanancia.setEnabled(false);
        btnDiasMayorVenta.setEnabled(false);
        btnAumentarVentas.setEnabled(false);
        btnReporteGeneral.setEnabled(false);
        btnReiniciar.setEnabled(true); // reiniciar siempre disponible
    }
}