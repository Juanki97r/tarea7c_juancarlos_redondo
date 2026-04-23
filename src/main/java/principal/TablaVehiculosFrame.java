package principal;

import java.awt.BorderLayout;
import java.io.IOException;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import modelos.Vehiculo;
import servicios.LeerJSON;

/**
 * Clase que crea una ventana (JFrame) con una tabla (JTable) para mostrar
 * los primeros 10 vehículos leídos del archivo JSON.
 * 
 * Utiliza el método leer10Primeros() de la clase LeerJSON para obtener
 * los vehículos y los muestra en una tabla con columnas personalizadas.
 * 
 * 
 * 
 */
public class TablaVehiculosFrame extends JFrame {

    // Modelo de tabla para gestionar los datos
    private DefaultTableModel tableModel;
    
    // Tabla que muestra los datos
    private JTable tabla;
    
    // Lista de vehículos a mostrar
    private List<Vehiculo> vehiculos;

    /**
     * Constructor que inicializa el JFrame y carga los datos.
     * 
     * @param title Título de la ventana
     */
    public TablaVehiculosFrame(String title) {
        // Llama al constructor de JFrame con el título
        super(title);
        
        // Inicializa los atributos
        inicializarComponentes();
        
        // Carga los vehículos desde el JSON
        cargarDatos();
        
        // Configura el JFrame después de inicializar componentes
        configurarFrame();
    }

    /**
     * Inicializa los componentes de la tabla:
     * - Define las columnas de la tabla
     * - Crea el modelo de tabla
     * - Crea la JTable con el modelo
     * - Añade la tabla a un JScrollPane para permitir scroll
     */
    private void inicializarComponentes() {
        // Array con los nombres de las columnas de la tabla
        // Cada posición representa una columna en el mismo orden
        String[] columnas = {
            "Marca",           // Columna 0: vehicleMake
            "Modelo",          // Columna 1: vehicleModel
            "Año",             // Columna 2: vehicleYear
            "VIN",             // Columna 3: vehicleVin
            "Color",           // Columna 4: vehicleColor
            "Matrícula"        // Columna 5: vehicleLicensePlate
        };

        // Crea un DefaultTableModel con las columnas definidas
        // Este modelo gestiona los datos de la tabla (filas y columnas)
        tableModel = new DefaultTableModel(columnas, 0) {
            // Override para hacer las celdas no editables
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Todas las celdas son de solo lectura
            }
        };

        // Crea la JTable con el modelo definido
        // JTable es el componente visual que muestra la tabla
        tabla = new JTable(tableModel);

        // Ajusta el ancho de las columnas para mejor visualización
        // Columna VIN más ancha porque suele tener códigos largos
        tabla.getColumnModel().getColumn(3).setPreferredWidth(180);
    }

    /**
     * Configura las propiedades del JFrame:
     * - Tamaño por defecto
     * - Posición al center
     * - Operación de cierre
     * - Añade el JScrollPane con la tabla
     */
    private void configurarFrame() {
        // Establece el tamaño de la ventana: ancho 900, alto 400 píxeles
        setSize(900, 400);

        // Centra la ventana en la pantalla
        setLocationRelativeTo(null);

        // Define que ocurre al cerrar la ventana:
        // EXIT_ON_CLOSE = terminar la aplicación al cerrar la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Crea un JScrollPane que contiene la tabla
        // JScrollPane proporciona barras de desplazamiento automáticas
        // cuando el contenido de la tabla excede el área visible
        JScrollPane scrollPane = new JScrollPane(tabla);

        // Añade el JScrollPane al centro del BorderLayout
        // BorderLayout.CENTER hace que ocupe todo el espacio disponible
        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Carga los datos desde el archivo JSON utilizando la clase LeerJSON.
     * Lee todos los vehículos y luego filtra los primeros 10.
     */
    private void cargarDatos() {
        try {
            // Crea un mapeador de objetos a JSON (ObjectMapper)
            // Necesario para leer el archivo JSON y convertirlo a objetos Java
            com.fasterxml.jackson.databind.ObjectMapper mapeador = 
                new com.fasterxml.jackson.databind.ObjectMapper();
            
            // Registra el módulo JavaTimeModule para manejar fechas según java time
            mapeador.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());

            // Lee el archivo JSON y lo mapea a una lista de objetos Vehiculo
            // constructCollectionType crea el tipo List<Vehiculo> para el mapeo
            vehiculos = mapeador.readValue(
                new java.io.File("vehiculos.json"),
                mapeador.getTypeFactory().constructCollectionType(List.class, Vehiculo.class)
            );

            // Obtiene los primeros 10 vehículos usando el método de LeerJSON
            List<Vehiculo> primeros10 = LeerJSON.leer10Primeros(vehiculos);

            // Añade cada vehículo a la tabla
            for (Vehiculo v : primeros10) {
                // Crea un array de objetos con los datos del vehículo
                // El orden debe coincidir con el orden de las columnas
                Object[] fila = {
                    v.getVehicleMake(),      // Marca
                    v.getVehicleModel(),     // Modelo
                    v.getVehicleYear(),      // Año
                    v.getVehicleVin(),       // VIN
                    v.getVehicleColor(),     // Color
                    v.getVehicleLicensePlate() // Matrícula
                };
                
                // Añade la fila al modelo de la tabla
                tableModel.addRow(fila);
            }

        } catch (IOException e) {
            // Manejo de excepciones: muestra el error si no se puede leer el archivo
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(
                this, 
                "Error al leer el archivo JSON: " + e.getMessage(),
                "Error",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Método principal para probar la ventana.
     * Crea y muestra el JFrame con los datos de los vehículos.
     * 
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        // Usa SwingUtilities.invokeLater para asegurar que la GUI se crea
        // en el Event Dispatch Thread (EDT), requerido para aplicaciones Swing
        javax.swing.SwingUtilities.invokeLater(() -> {
            // Crea una nueva instancia del frame con el título especificado
            TablaVehiculosFrame frame = new TablaVehiculosFrame(
                "Catálogo de Vehículos - Primeros 10"
            );
            
            // Hace visible el frame
            frame.setVisible(true);
        });
    }
}
