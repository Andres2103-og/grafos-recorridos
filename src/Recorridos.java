import java.util.*;

public class Recorridos {

    public static class ResultadoDijkstra<E> {
        private Map<Nodo<E>, Double> distancias;
        private Map<Nodo<E>, Nodo<E>> predecesores;
        private Nodo<E> origen;

        ResultadoDijkstra(Nodo<E> origen,
                          Map<Nodo<E>, Double> distancias,
                          Map<Nodo<E>, Nodo<E>> predecesores) {
            this.origen = origen;
            this.distancias = distancias;
            this.predecesores = predecesores;
        }

        public Map<Nodo<E>, Double> getDistancias() {
            return distancias;
        }

        public double distanciaA(Nodo<E> destino) {
            return distancias.getOrDefault(destino, Double.POSITIVE_INFINITY);
        }

        public List<Nodo<E>> caminoA(Nodo<E> destino) {
            LinkedList<Nodo<E>> camino = new LinkedList<>();

            if (distanciaA(destino) == Double.POSITIVE_INFINITY) {
                return camino;
            }

            Nodo<E> actual = destino;
            while (actual != null) {
                camino.addFirst(actual);
                actual = predecesores.get(actual);
            }

            return camino;
        }
    }

    private static class NodoDistancia<E> {
        Nodo<E> nodo;
        double distancia;

        NodoDistancia(Nodo<E> nodo, double distancia) {
            this.nodo = nodo;
            this.distancia = distancia;
        }
    }

    public static <E> List<Nodo<E>> dfs(Grafo<E> grafo, Nodo<E> inicio) {
        List<Nodo<E>> orden = new ArrayList<>();
        Set<Nodo<E>> visitados = new HashSet<>();
        dfs(grafo, inicio, visitados, orden);
        return orden;
    }

    private static <E> void dfs(Grafo<E> grafo, Nodo<E> actual,
                                Set<Nodo<E>> visitados, List<Nodo<E>> orden) {
        visitados.add(actual);
        orden.add(actual);

        for (Arista<E> arista : grafo.obtenerVecinos(actual)) {
            Nodo<E> vecino = arista.getDestino();
            if (!visitados.contains(vecino)) {
                dfs(grafo, vecino, visitados, orden);
            }
        }
    }

    public static <E> List<Nodo<E>> bfs(Grafo<E> grafo, Nodo<E> inicio) {
        List<Nodo<E>> orden = new ArrayList<>();
        Set<Nodo<E>> visitados = new HashSet<>();
        Queue<Nodo<E>> cola = new ArrayDeque<>();

        visitados.add(inicio);
        cola.add(inicio);

        while (!cola.isEmpty()) {
            Nodo<E> actual = cola.poll();
            orden.add(actual);

            for (Arista<E> arista : grafo.obtenerVecinos(actual)) {
                Nodo<E> vecino = arista.getDestino();
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }

        return orden;
    }

    public static <E> ResultadoDijkstra<E> dijkstra(Grafo<E> grafo, Nodo<E> origen) {
        Map<Nodo<E>, Double> distancias = new HashMap<>();
        Map<Nodo<E>, Nodo<E>> predecesores = new HashMap<>();
        PriorityQueue<NodoDistancia<E>> cola =
            new PriorityQueue<>(Comparator.comparingDouble(nd -> nd.distancia));

        for (Nodo<E> nodo : grafo.obtenerNodos()) {
            distancias.put(nodo, Double.POSITIVE_INFINITY);
            for (Arista<E> arista : grafo.obtenerVecinos(nodo)) {
                if (arista.getPeso() < 0) {
                    throw new IllegalArgumentException("Dijkstra no admite pesos negativos");
                }
            }
        }

        if (!distancias.containsKey(origen)) {
            throw new IllegalArgumentException("Origen inexistente");
        }

        distancias.put(origen, 0.0);
        cola.add(new NodoDistancia<>(origen, 0.0));

        while (!cola.isEmpty()) {
            NodoDistancia<E> actual = cola.poll();
            Nodo<E> u = actual.nodo;

            if (actual.distancia > distancias.get(u)) {
                continue;
            }

            for (Arista<E> arista : grafo.obtenerVecinos(u)) {
                Nodo<E> v = arista.getDestino();
                double nueva = distancias.get(u) + arista.getPeso();

                if (nueva < distancias.get(v)) {
                    distancias.put(v, nueva);
                    predecesores.put(v, u);
                    cola.add(new NodoDistancia<>(v, nueva));
                }
            }
        }

        return new ResultadoDijkstra<>(origen, distancias, predecesores);
    }
}
