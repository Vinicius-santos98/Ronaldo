import java.util.LinkedList;
import java.util.Queue;

/**
 * Representa um grafo não-direcionado usando matriz de adjacência
 * e implementa a Busca em Largura (BFS).
 */
public class Grafo {

    // Matriz de adjacência do grafo
    private int[][] matrizAdjacencia;

    // Quantidade de vértices
    private int numVertices;

    /**
     * Construtor do grafo.
     */
    public Grafo(int numVertices) {
        this.numVertices = numVertices;
        this.matrizAdjacencia = new int[numVertices][numVertices];
    }

    /**
     * Adiciona uma aresta não-direcionada entre v e w.
     */
    public void adicionarAresta(int v, int w) {
        if (v >= 0 && v < numVertices && w >= 0 && w < numVertices) {
            matrizAdjacencia[v][w] = 1;
            matrizAdjacencia[w][v] = 1; // grafo NÃO-direcionado
        } else {
            System.out.println("Aresta inválida: (" + v + ", " + w + ")");
        }
    }

    /**
     * BFS simples: retorna apenas a ordem de visita dos vértices.
     * (Mantida como versão "limpa", sem prints extras)
     */
    public String bfs(int verticeInicial) {
        StringBuilder ordemVisita = new StringBuilder();
        boolean[] visitados = new boolean[numVertices];
        Queue<Integer> fila = new LinkedList<>();

        visitados[verticeInicial] = true;
        fila.add(verticeInicial);

        while (!fila.isEmpty()) {
            int verticeAtual = fila.poll();
            ordemVisita.append(verticeAtual).append(" ");

            for (int j = 0; j < numVertices; j++) {
                if (matrizAdjacencia[verticeAtual][j] == 1 && !visitados[j]) {
                    visitados[j] = true;
                    fila.add(j);
                }
            }
        }

        return ordemVisita.toString().trim();
    }


    //  4
    public boolean[] bfsDetalhada(int verticeInicial) {
        boolean[] visitados = new boolean[numVertices];
        Queue<Integer> fila = new LinkedList<>();

        System.out.println("\n=== BFS DETALHADA a partir do vértice " + verticeInicial + " ===");

        visitados[verticeInicial] = true;
        fila.add(verticeInicial);
        imprimirEstadoFilaEVisitados(fila, visitados);

        while (!fila.isEmpty()) {
            int verticeAtual = fila.poll();
            System.out.println("\nRemovendo da fila: " + verticeAtual);

            for (int j = 0; j < numVertices; j++) {
                if (matrizAdjacencia[verticeAtual][j] == 1 && !visitados[j]) {
                    System.out.println("   Encontrado vizinho não visitado: " + j);
                    visitados[j] = true;
                    System.out.println("   Marcando " + j + " como visitado.");
                    fila.add(j);
                    System.out.println("   Enfileirando " + j + ".");
                }
            }

            imprimirEstadoFilaEVisitados(fila, visitados);
        }

        System.out.println("=== FIM da BFS detalhada a partir de " + verticeInicial + " ===\n");
        return visitados;
    }

    // Método auxiliar para mostrar a fila e os visitados
    private void imprimirEstadoFilaEVisitados(Queue<Integer> fila, boolean[] visitados) {
        System.out.println("   Fila atual: " + fila);
        System.out.print("   Visitados até agora: ");
        for (int i = 0; i < numVertices; i++) {
            if (visitados[i]) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public int getNumVertices() {
        return numVertices;
    }

    //  2
    //

    // ============================================================
    public void percorrerTodosComponentes() {
        boolean[] visitados = new boolean[numVertices];
        int numeroComponente = 1;

        System.out.println("\n=== Percorrendo TODOS os componentes do grafo (BFS simples) ===");

        for (int i = 0; i < numVertices; i++) {
            if (!visitados[i]) {
                System.out.print("Componente " + numeroComponente + " iniciando em " + i + ": ");

                Queue<Integer> fila = new LinkedList<>();
                visitados[i] = true;
                fila.add(i);

                while (!fila.isEmpty()) {
                    int atual = fila.poll();
                    System.out.print(atual + " ");

                    for (int j = 0; j < numVertices; j++) {
                        if (matrizAdjacencia[atual][j] == 1 && !visitados[j]) {
                            visitados[j] = true;
                            fila.add(j);
                        }
                    }
                }

                System.out.println();
                numeroComponente++;
            }
        }

        System.out.println("=== FIM do percurso de todos os componentes ===\n");
    }
}
