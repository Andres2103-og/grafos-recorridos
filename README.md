# Grafos: representaciones y recorridos

Implementacion en Java de grafos con listas y matrices de adyacencia, con los recorridos DFS, BFS y Dijkstra.

## Estructura

- `Nodo`, `Arista`: elementos basicos del grafo.
- `Grafo`: interfaz comun.
- `Grafo_LA`: lista de adyacencia.
- `Grafo_MA`: matriz de adyacencia.
- `Recorridos`: DFS, BFS y Dijkstra.
- `MainClass`: tres casos de uso.

## Casos

1. Red social: no dirigido, sin etiquetas (lista de adyacencia).
2. Conectividad entre ciudades: dirigido, sin etiquetas (matriz de adyacencia).
3. Rutas de envio y costos: dirigido, con etiquetas (lista de adyacencia).

## Ejecucion

```
Escriba estos dos comandos, uno por uno, con Enter después de cada uno:
javac -d out src/*.java
java -cp out MainClass
```
