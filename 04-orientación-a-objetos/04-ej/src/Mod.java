class Mod {
    String nombre;
    String version;
    String loader = "Forge";
    int descargas = 0;

    Mod(String nombre, String version) {
        this.nombre = nombre; // si aqui pongo nombre = nombre, no apunta a lo que tiene que apuntar y en mostrarFicha() donde tiene que ir el nombre está null.
        this.version = version;
    }

    public void mostrarFicha() {
        System.out.println(this.nombre + " v" + this.version + " [" + this.loader + "] - " + this.descargas);
    }

    public String formatearFicha() {
        String texto = this.nombre + " v" + this.version + " [" + this.loader + "] - " + this.descargas;
        return texto;
    }

    public int sumarDescargas(int cantidad) {
        return this.descargas += cantidad;
    }
}