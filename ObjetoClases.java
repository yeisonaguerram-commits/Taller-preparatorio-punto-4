public class ObjetoClases {
    int numerosilla;
    int fila;
    double precio;
    int estado;

    public ObjetoClases(int numerosilla, int fila, int precio, int estado) {
        this.numerosilla = numerosilla;
        this.fila = fila;
        this.precio = precio;
        this.estado = estado;
    }
    public int getNumerosilla() {
        return numerosilla;
    }
    public void setNumerosilla(int numerosilla) {
        this.numerosilla = numerosilla;
    }
    public int getFila() {
        return fila;
    }
    public void setFila(int fila) {
        this.fila = fila;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public int getEstado() {
        return estado;
    }
    public void setEstado(int estado) {
        this.estado = estado;
    }

}
