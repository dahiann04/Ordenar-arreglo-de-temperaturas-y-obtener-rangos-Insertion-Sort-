public class Temperaturas {

    private double[] temperaturas = {45.3, 12.6, 42.3, 10.5, 14.7};
    private double[] ordenado;

    public void mostrarArregloOriginal() {
        System.out.println("Arreglo original:");
        imprimir(temperaturas);
    }

    public void ordenarTemperaturas() {

        ordenado = temperaturas.clone(); // Copia del arreglo

        for (int i = 1; i < ordenado.length; i++) {
            double valor = ordenado[i];
            int j = i - 1;

            while (j >= 0 && ordenado[j] > valor) {
                ordenado[j + 1] = ordenado[j];
                j--;
            }

            ordenado[j + 1] = valor;
        }
    }

    public void mostrarResultados() {
        System.out.println("Arreglo ordenado:");
        imprimir(ordenado);

        double min = ordenado[0];
        double max = ordenado[ordenado.length - 1];
        double rango = max - min;

        System.out.println("\nTemperatura mínima: " + min);
        System.out.println("Temperatura máxima: " + max);
        System.out.println("Rango: " + rango);

        System.out.println("temperaturas más bajas:");
        for (int i = 0; i < Math.min(3, ordenado.length); i++) {
            System.out.println(ordenado[i]);
        }

        System.out.println(" temperaturas más altas:");
        for (int i = Math.max(ordenado.length - 3, 0); i < ordenado.length; i++) {
            System.out.println(ordenado[i]);
        }
    }
    private void imprimir(double[] arr) {
        for (double v : arr) {
            System.out.print(v + " ");
        }
        System.out.println();
    }
}
