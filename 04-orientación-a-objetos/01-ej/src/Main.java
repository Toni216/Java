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

        System.out.println(mod.nombre + mod.descargas);
        System.out.println(mod2.nombre + mod2.descargas);

        // Preguntas:
        // 1. La clase es Mod.java y el objeto es lo que creo en main.
        // 2. No, no tiene sentido, cuando lo cambias estás definiendo de cual lo haces.
    }
}