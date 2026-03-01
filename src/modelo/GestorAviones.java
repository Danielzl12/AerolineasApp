package modelo;

import java.util.ArrayList;

/*
 * Clase que gestiona la lista de aviones y contiene
 * todas las funciones y procedimientos del sistema:
 *   - Almacenar ventas en la matriz
 *   - Encontrar el avion de mayor y menor ganancia semanal
 *   - Mostrar el dia de mayor venta por avion
 *   - Aumentar en 20% las ventas que esten por debajo del promedio diario
 */
public class GestorAviones {

    // Lista que almacena todos los aviones registrados
    private ArrayList<Avion> aviones;

    // Constructor: inicializa la lista vacia
    public GestorAviones() {
        aviones = new ArrayList<>();
    }

    /*
     * Funcion: almacenar las ventas de cada avion en la matriz.
     * Recibe el indice del avion en la lista y un arreglo de 7 valores
     * (uno por dia), y los guarda dentro del objeto Avion correspondiente.
     */
    public void almacenarVentas(int indiceAvion, double[] ventas) {
        if (indiceAvion >= 0 && indiceAvion < aviones.size()) {
            Avion avion = aviones.get(indiceAvion);
            for (int i = 0; i < 7; i++) {
                avion.setVentaDia(i, ventas[i]);
            }
        }
    }

    // Agrega un nuevo avion a la lista con el nombre dado
    public void agregarAvion(String nombre) {
        aviones.add(new Avion(nombre));
    }

    // Retorna la lista completa de aviones
    public ArrayList<Avion> getAviones() {
        return aviones;
    }

    // Retorna cuantos aviones hay registrados
    public int getCantidad() {
        return aviones.size();
    }

    /*
     * Funcion: recorre la lista comparando el total semanal de cada avion
     * y retorna el que mayor ganancia tuvo en la semana.
     */
    public Avion avionMayorGanancia() {
        if (aviones.isEmpty()) return null;
        Avion max = aviones.get(0); // se asume el primero como maximo inicial
        for (Avion a : aviones) {
            if (a.getTotalSemana() > max.getTotalSemana()) {
                max = a;
            }
        }
        return max;
    }

    /*
     * Funcion: recorre la lista comparando el total semanal de cada avion
     * y retorna el que menor ganancia tuvo en la semana.
     */
    public Avion avionMenorGanancia() {
        if (aviones.isEmpty()) return null;
        Avion min = aviones.get(0); // se asume el primero como minimo inicial
        for (Avion a : aviones) {
            if (a.getTotalSemana() < min.getTotalSemana()) {
                min = a;
            }
        }
        return min;
    }

    /*
     * Funcion: recorre todos los aviones y para cada uno identifica
     * el dia de la semana en que tuvo la mayor venta.
     * Retorna el resultado formateado como texto para mostrarlo en pantalla.
     */
    public String reporteDiasMayorVenta() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== DIA DE MAYOR VENTA POR AVION ===\n\n");
        for (Avion a : aviones) {
            int diaMayor = a.getDiaMayorVenta();
            sb.append(String.format("%-20s -> %s: $%.2f%n",
                    a.getNombre(), Avion.DIAS[diaMayor], a.getVentaDia(diaMayor)));
        }
        return sb.toString();
    }

    /*
     * Procedimiento: recorre cada avion y cada uno de sus dias.
     * Si la venta de ese dia esta por debajo del promedio diario del avion,
     * la aumenta en un 20%.
     * Tambien genera un texto con el detalle de los cambios realizados.
     */
    public String aumentarVentasBajas() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== VENTAS AUMENTADAS AL 20% (BAJO PROMEDIO DIARIO) ===\n\n");
        int contadorAjustes = 0;

        for (Avion avion : aviones) {
            // Calcular el promedio diario del avion actual
            double promedio = avion.getPromedioDiario();
            sb.append(String.format("%-20s (Promedio diario: $%.2f):%n", avion.getNombre(), promedio));

            boolean tuvoAjuste = false;

            for (int i = 0; i < 7; i++) {
                double ventaOriginal = avion.getVentaDia(i);

                // Solo se aplica el aumento si la venta esta por debajo del promedio
                if (ventaOriginal < promedio) {
                    double nuevaVenta = ventaOriginal * 1.20; // aumento del 20%
                    avion.setVentaDia(i, nuevaVenta);
                    sb.append(String.format("   %-12s: $%.2f -> $%.2f (+20%%)%n",
                            Avion.DIAS[i], ventaOriginal, nuevaVenta));
                    tuvoAjuste = true;
                    contadorAjustes++;
                }
            }

            // Si ningun dia fue ajustado, se informa
            if (!tuvoAjuste) {
                sb.append("   Ningun dia estuvo por debajo del promedio.\n");
            }
            sb.append("\n");
        }

        sb.append(String.format("Total de ajustes realizados: %d%n", contadorAjustes));
        return sb.toString();
    }

    /*
     * Genera un reporte general con todos los aviones,
     * sus ventas por dia y el total de la semana,
     * organizado en formato de tabla de texto.
     */
    public String reporteGeneral() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE GENERAL DE VENTAS ===\n\n");

        // Encabezado de la tabla
        sb.append(String.format("%-20s", "Avion"));
        for (String dia : Avion.DIAS) {
            sb.append(String.format("%-12s", dia));
        }
        sb.append(String.format("%-12s%n", "TOTAL"));
        sb.append("-".repeat(120)).append("\n");

        // Una fila por cada avion
        for (Avion a : aviones) {
            sb.append(String.format("%-20s", a.getNombre()));
            for (int i = 0; i < 7; i++) {
                sb.append(String.format("%-12.2f", a.getVentaDia(i)));
            }
            sb.append(String.format("%-12.2f%n", a.getTotalSemana()));
        }

        return sb.toString();
    }

    // Vacia la lista de aviones para reiniciar el sistema
    public void limpiar() {
        aviones.clear();
    }
}