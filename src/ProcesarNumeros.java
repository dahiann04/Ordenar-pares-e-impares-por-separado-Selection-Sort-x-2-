import java.util.Scanner;

public class ProcesarNumeros {

    private int[] arregloOriginal;
    private int[] pares;
    private int[] impares;

    public void ejecutar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántos números deseas ingresar? ");
        int n = sc.nextInt();

        arregloOriginal = new int[n];
        System.out.println("Ingresa los " + n + " números:");
        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            arregloOriginal[i] = sc.nextInt();
        }
        separarParesImpares();
        Sort.ordenar(pares);
        Sort.ordenar(impares);

        mostrarResultados();

        sc.close();
    }

    private void separarParesImpares() {
        int cP = 0, cI = 0;

        // Contar pares e impares
        for (int num : arregloOriginal) {
            if (num % 2 == 0) cP++;
            else cI++;
        }

        pares = new int[cP];
        impares = new int[cI];

        int ip = 0, ii = 0;

        for (int num : arregloOriginal) {
            if (num % 2 == 0) {
                pares[ip++] = num;
            } else {
                impares[ii++] = num;
            }
        }
    }

    private void mostrarResultados() {
        System.out.println("\n--- RESULTADOS ---");

        System.out.print("Arreglo original: ");
        imprimir(arregloOriginal);

        System.out.print("Pares ordenados: ");
        imprimir(pares);

        System.out.print("Impares ordenados: ");
        imprimir(impares);
    }

    private void imprimir(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
    }
}
