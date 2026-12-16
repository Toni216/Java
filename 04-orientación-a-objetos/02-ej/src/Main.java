public class Main {
    public static void main(String[] args) {
        Mod mod = new Mod("DGTF", "1.2.1");
        Mod mod2 = new Mod("PT", "1.4.0");
//        Mod mod3 = new Mod(); // yo creo que dará error V efectivamente

        System.out.println(mod.nombre + " " + mod.descargas + " " + mod.loader);
        System.out.println(mod2.nombre + " " + mod2.descargas + " " + mod2.loader);

        // Pregunta:
        // No tengo ni idea de que tiene que ver eso con los primitivos y referencia.
    }
}