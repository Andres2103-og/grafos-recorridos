import java.util.*;

public class Grafo_LA<E> implements Grafo<E> {

    private Map<Nodo<E>, List<Arista<E>>> adyacencias;
    private boolean dirigido;

    public Grafo_LA(boolean dirigido) {
        this.dirigido = dirigido;
        adyacencias = new LinkedHashMap<>();
    }

    @Override
    public void agregarNodo(Nodo<E> nodo) {
        if (!adyacencias.containsKey(nodo)) {
            adyacencias.put(nodo, new ArrayList<>());
        }
    }

    @Override
    public void agregarArista(Nodo<E> origen, Nodo<E> destino, double peso) {
        if (!adyacencias.containsKey(origen) || !adyacencias.containsKey(destino)) {
            throw new IllegalArgumentException("Los nodos deben existir previamente");
        }

        adyacencias.get(origen).add(new Arista<>(destino, peso));

        if (!dirigido) {
            adyacencias.get(destino).add(new Arista<>(origen, peso));
        }
    }

    @Override
    public void agregarArista(Nodo<E> origen, Nodo<E> destino) {
        agregarArista(origen, destino, 1.0);
    }

    @Override
    public List<Arista<E>> obtenerVecinos(Nodo<E> nodo) {
        if (!adyacencias.containsKey(nodo)) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(adyacencias.get(nodo));
    }

    @Override
    public Set<Nodo<E>> obtenerNodos() {
        return Collections.unmodifiableSet(adyacencias.keySet());
    }

    public int cantidadNodos() {
        return adyacencias.size();
    }

    @Override
    public void mostrarGrafo() {
        System.out.println("Lista de adyacencia:");

        for (Nodo<E> nodo : adyacencias.keySet()) {
            System.out.print("  " + nodo.getDato() + " -> ");
            for (Arista<E> arista : adyacencias.get(nodo)) {
                System.out.print(arista + " ");
            }
            System.out.println();
        }
    }
}
