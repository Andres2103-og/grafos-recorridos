public class Arista<E> {

    private Nodo<E> destino;
    private double peso;

    public Arista(Nodo<E> destino, double peso) {
        this.destino = destino;
        this.peso = peso;
    }

    public Nodo<E> getDestino() {
        return destino;
    }

    public double getPeso() {
        return peso;
    }

    @Override
    public String toString() {
        return destino.getDato() + "(" + peso + ")";
    }
}
