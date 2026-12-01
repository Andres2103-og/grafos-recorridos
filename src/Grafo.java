import java.util.Collection;
import java.util.List;

public interface Grafo<E> {

    void agregarNodo(Nodo<E> nodo);

    void agregarArista(Nodo<E> origen, Nodo<E> destino, double peso);

    void agregarArista(Nodo<E> origen, Nodo<E> destino);

    Collection<Nodo<E>> obtenerNodos();

    List<Arista<E>> obtenerVecinos(Nodo<E> nodo);

    void mostrarGrafo();
}
