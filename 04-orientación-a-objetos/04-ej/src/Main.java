public class Main {
    public static void main(String[] args) {
        Mod mod = new Mod("DGTF", "1.2.0");
        Mod mod2 = new Mod("PT", "1.5.0");
//        Mod mod3 = new Mod(); Aquí hay error porque no estás asignandolos cuando lo pide, antes no lo pedía y podía pasar.

        mod.mostrarFicha();
        mod2.mostrarFicha();
        mod.sumarDescargas(100);
        mod2.sumarDescargas(150);
        mod.mostrarFicha();
        mod2.mostrarFicha();

        // Pregunta:
        // Porque el this apunta al valor de cada objeto.
        // Porque están dentro de la clase.
    }
}