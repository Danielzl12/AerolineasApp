package modelo;

/*
 * Clase que representa un avion dentro del sistema.
 * Cada avion tiene un nombre y un arreglo con sus ventas
 * por cada dia de la semana (7 dias en total).
 */
public class Avion {

    private String nombre;
    private double[] ventasDiarias; // arreglo de 7 posiciones, una por cada dia

    // Arreglo con los nombres de los dias, usado para mostrar resultados
    public static final String[] DIAS = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};

    /*
     * Constructor: recibe el nombre del avion e inicializa
     * el arreglo de ventas con 7 posiciones en cero.
     */
    public Avion(String nombre) {
        this.nombre = nombre;
        this.ventasDiarias = new double[7];
    }

    // Retorna el nombre del avion
    public String getNombre() {
        return nombre;
    }

    // Retorna el arreglo completo de ventas diarias
    public double[] getVentasDiarias() {
        return ventasDiarias;
    }

    /*
     * Guarda la venta de un dia especifico.
     * El parametro dia va de 0 (Lunes) a 6 (Domingo).
     */
    public void setVentaDia(int dia, double venta) {
        if (dia >= 0 && dia < 7) {
            ventasDiarias[dia] = venta;
        }
    }

    // Retorna la venta de un dia especifico
    public double getVentaDia(int dia) {
        return ventasDiarias[dia];
    }

    /*
     * Calcula y retorna el total de ventas de toda la semana
     * sumando los 7 dias del arreglo.
     */
    public double getTotalSemana() {
        double total = 0;
        for (double v : ventasDiarias) {
            total += v;
        }
        return total;
    }

    /*
     * Calcula el promedio de ventas diarias del avion.
     * Se usa para comparar cada dia contra este valor
     * al momento de aplicar el aumento del 20%.
     */
    public double getPromedioDiario() {
        return getTotalSemana() / 7;
    }

    /*
     * Recorre el arreglo de ventas y retorna el indice del dia
     * con la venta mas alta.
     * El indice corresponde a la posicion en el arreglo DIAS.
     */
    public int getDiaMayorVenta() {
        int maxIdx = 0;
        for (int i = 1; i < 7; i++) {
            if (ventasDiarias[i] > ventasDiarias[maxIdx]) {
                maxIdx = i;
            }
        }
        return maxIdx;
    }

    // Retorna el nombre del avion cuando se muestra como texto
    @Override
    public String toString() {
        return nombre;
    }
}