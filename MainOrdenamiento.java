import java.util.Arrays;

/**
 * Clase ejecutable para validar QuickSort y ShellSort en consola.
 */
public class MainOrdenamiento {

    public static void main(String[] args) {
        int[] datosOriginales = {64, 25, 12, 22, 11, 90, 3, 45, 12};

        int[] arregloShell = Arrays.copyOf(datosOriginales, datosOriginales.length);
        int[] arregloQuick = Arrays.copyOf(datosOriginales, datosOriginales.length);

        System.out.println("=== PRUEBA DE METODOS DE ORDENAMIENTO (UNIDAD 5) ===");
        System.out.print("Arreglo original: ");
        ShellSort.imprimirArreglo(datosOriginales);

        System.out.println("\n--- ShellSort ---");
        ShellSort.ordenar(arregloShell);
        System.out.print("Arreglo ordenado: ");
        ShellSort.imprimirArreglo(arregloShell);

        System.out.println("\n--- QuickSort ---");
        QuickSort.ordenar(arregloQuick);
        System.out.print("Arreglo ordenado: ");
        QuickSort.imprimirArreglo(arregloQuick);
    }
}
