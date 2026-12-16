public class Main {
    public static void main(String[] args) {
        Mod mod = new Mod("DGTF", "1.2.1", "forge", 200);
        Mod mod2 = new Mod("PT", "1.4.0", "forge", 500);

        System.out.println(mod.nombre + mod.descargas);
        System.out.println(mod2.nombre + mod2.descargas);

        // Preguntas:
        // 1. La clase es Mod.java y el objeto es lo que creo en main.
        // 2. No, no tiene sentido, cuando lo cambias estás definiendo de cual lo haces.
    }
}