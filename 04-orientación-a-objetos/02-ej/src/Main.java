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
        Mod mod3 = new Mod(); // tendrá todo en null X descargas está en 0.

        System.out.println(mod.nombre + " " + mod.descargas + " " + mod.loader);
        System.out.println(mod2.nombre + " " + mod2.descargas + " " + mod2.loader);
        System.out.println(mod3.nombre + " " + mod3.descargas + " " + mod3.loader);

        // Pregunta:
        // No tengo ni idea de que tiene que ver eso con los primitivos y referencia.
        // Supongo porque 0 es falsy de por si.
    }
}