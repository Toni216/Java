public class Main {
    public static void main(String[] args) {
        Mod mod = new Mod();
        mod.nombre = "DGTF";
        mod.descargas = 50;
        mod.loader = "Forge";
        mod.version = "1.2.0";
        Mod mod2 = new Mod();
        mod2.nombre = "PT";
        mod2.descargas = 100;
        mod2.loader = "Forge";
        mod2.version = "1.4.0";
        Mod mod3 = new Mod();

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