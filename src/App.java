public class App {
    public static void main(String[] args) {
        Temperaturas gestor = new Temperaturas();

        gestor.mostrarArregloOriginal();
        gestor.ordenarTemperaturas();
        gestor.mostrarResultados();
    }
}
