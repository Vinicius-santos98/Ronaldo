import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Classe principal para testar o grafo e as variações da BFS.
 */
public class Main {

    public static void main(String[] args) {

        // Aqui você pode deixar fixo ou, se quiser, ler do usuário.
        int numV = 7; // vértices de 0 a 6
        Grafo grafo = new Grafo(numV);

        // Grafo de exemplo (mesmo do PDF):
        grafo.adicionarAresta(0, 1);
        grafo.adicionarAresta(0, 2);
        grafo.adicionarAresta(1, 3);
        grafo.adicionarAresta(1, 4);
        grafo.adicionarAresta(2, 5);
        grafo.adicionarAresta(2, 6);

        Scanner scanner = new Scanner(System.in);

        //
        // INTERVENÇÃO 1:
        //
        int inicio;

        while (true) {
            System.out.print("Digite o vértice inicial (0 a " + (numV - 1) + "): ");
            try {
                inicio = scanner.nextInt();

                if (inicio < 0 || inicio >= grafo.getNumVertices()) {
                    System.out.println("Valor fora do intervalo válido. Digite um número entre 0 e " + (numV - 1) + ".");
                } else {
                    // valor válido
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite um NÚMERO INTEIRO.");
                scanner.nextLine(); // limpa o buffer para evitar loop infinito
            }
        }

        //
        //  4

        boolean[] visitados = grafo.bfsDetalhada(inicio);

        // Também podemos exibir a ordem final usando a BFS simples:
        String ordemSimples = grafo.bfs(inicio);
        System.out.println("Ordem de visita (BFS simples) a partir de " + inicio + ": " + ordemSimples);

        //
        //  2

        boolean possuiInalcancaveis = false;
        StringBuilder naoAlcancados = new StringBuilder();

        for (int i = 0; i < grafo.getNumVertices(); i++) {
            if (!visitados[i]) {
                possuiInalcancaveis = true;
                naoAlcancados.append(i).append(" ");
            }
        }

        if (possuiInalcancaveis) {
            System.out.println("\nATENÇÃO: O grafo possui vértices NÃO alcançáveis a partir de " + inicio + ".");
            System.out.println("Vértices não alcançados pela BFS: " + naoAlcancados.toString().trim());
        } else {
            System.out.println("\nTodos os vértices foram alcançados a partir de " + inicio + ". O grafo é conexo (do ponto de vista desse vértice).");
        }


        // I 29
        System.out.println("\nDeseja percorrer todos os componentes do grafo? (1 = sim / outro = não)");
        int opcao = 0;
        try {
            opcao = scanner.nextInt();
        } catch (InputMismatchException e) {
            // se não for número, simplesmente não percorre
        }

        if (opcao == 1) {
            grafo.percorrerTodosComponentes();
        } else {
            System.out.println("Percurso de todos os componentes NÃO solicitado.");
        }

        scanner.close();
    }
}
