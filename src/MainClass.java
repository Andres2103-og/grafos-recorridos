import java.util.*;

public class MainClass {

    private static <E> String formato(List<Nodo<E>> nodos) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nodos.size(); i++) {
            sb.append(nodos.get(i).getDato());
            if (i < nodos.size() - 1) {
                sb.append(" -> ");
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {

        System.out.println("=== CASO 1: red social (no dirigido, sin etiquetas) ===");

        Nodo<String> ana = new Nodo<>(0, "Ana");
        Nodo<String> luis = new Nodo<>(1, "Luis");
        Nodo<String> marta = new Nodo<>(2, "Marta");
        Nodo<String> pedro = new Nodo<>(3, "Pedro");
        Nodo<String> sofia = new Nodo<>(4, "Sofia");

        Grafo<String> redSocial = new Grafo_LA<>(false);
        redSocial.agregarNodo(ana);
        redSocial.agregarNodo(luis);
        redSocial.agregarNodo(marta);
        redSocial.agregarNodo(pedro);
        redSocial.agregarNodo(sofia);

        redSocial.agregarArista(ana, luis);
        redSocial.agregarArista(ana, marta);
        redSocial.agregarArista(luis, pedro);
        redSocial.agregarArista(marta, pedro);
        redSocial.agregarArista(pedro, sofia);

        redSocial.mostrarGrafo();
        System.out.println("DFS desde Ana: " + formato(Recorridos.dfs(redSocial, ana)));
        System.out.println("BFS desde Ana: " + formato(Recorridos.bfs(redSocial, ana)));


        System.out.println();
        System.out.println("=== CASO 2: conectividad entre ciudades (dirigido, sin etiquetas) ===");

        Nodo<String> cali = new Nodo<>(0, "Cali");
        Nodo<String> palmira = new Nodo<>(1, "Palmira");
        Nodo<String> buga = new Nodo<>(2, "Buga");
        Nodo<String> tulua = new Nodo<>(3, "Tulua");
        Nodo<String> armenia = new Nodo<>(4, "Armenia");

        Grafo<String> conectividad = new Grafo_MA<>(true);
        conectividad.agregarNodo(cali);
        conectividad.agregarNodo(palmira);
        conectividad.agregarNodo(buga);
        conectividad.agregarNodo(tulua);
        conectividad.agregarNodo(armenia);

        conectividad.agregarArista(cali, palmira);
        conectividad.agregarArista(cali, buga);
        conectividad.agregarArista(palmira, buga);
        conectividad.agregarArista(buga, tulua);
        conectividad.agregarArista(tulua, armenia);
        conectividad.agregarArista(armenia, cali);

        conectividad.mostrarGrafo();
        System.out.println("DFS desde Cali: " + formato(Recorridos.dfs(conectividad, cali)));
        System.out.println("BFS desde Cali: " + formato(Recorridos.bfs(conectividad, cali)));


        System.out.println();
        System.out.println("=== CASO 3: rutas de envio y costos (dirigido, con etiquetas) ===");

        Grafo<String> envios = new Grafo_LA<>(true);
        envios.agregarNodo(cali);
        envios.agregarNodo(palmira);
        envios.agregarNodo(buga);
        envios.agregarNodo(tulua);
        envios.agregarNodo(armenia);

        envios.agregarArista(cali, palmira, 30);
        envios.agregarArista(cali, buga, 70);
        envios.agregarArista(palmira, buga, 40);
        envios.agregarArista(buga, tulua, 25);
        envios.agregarArista(tulua, armenia, 65);
        envios.agregarArista(buga, armenia, 90);

        envios.mostrarGrafo();
        System.out.println("DFS desde Cali: " + formato(Recorridos.dfs(envios, cali)));
        System.out.println("BFS desde Cali: " + formato(Recorridos.bfs(envios, cali)));

        Recorridos.ResultadoDijkstra<String> resultado = Recorridos.dijkstra(envios, cali);
        System.out.println("Distancias minimas desde Cali:");
        for (Nodo<String> nodo : envios.obtenerNodos()) {
            System.out.println("  " + nodo.getDato() + ": " + resultado.distanciaA(nodo));
        }
        System.out.println("Ruta Cali a Armenia: " + formato(resultado.caminoA(armenia))
                + " (costo " + resultado.distanciaA(armenia) + ")");
    }
}
