// Aula15.java
package ifgoiano.aula15;

import java.util.Random;
import java.util.Stack; // Usaremos a implementação de Pilha (Stack) nativa do Java, que é dinâmica.

/**
 * @author Mario Henrique
 *
 * Exercício de manipulação de pilhas dinâmicas em Java.
 * Fase 1: Preenche 3 pilhas com 100 números aleatórios (1-9).
 * Fase 2: Move itens entre as pilhas com base em 100 sorteios (1-3),
 * até 100 iterações ou uma pilha de origem esvaziar.
 */
public class Aula15 {

    /**
     * Método principal (main) que executa as fases do exercício.
     * @param args
     */
    public static void main(String[] args) {

        // --- Inicialização ---
        // Usamos java.util.Stack, que é uma estrutura de pilha dinâmica (baseada em Vetor).
        Stack<Integer> pilha1 = new Stack<>();
        Stack<Integer> pilha2 = new Stack<>();
        Stack<Integer> pilha3 = new Stack<>();
        Random random = new Random();

        // --- Fase 1: Preenchimento ---
        System.out.println("--- Fase 1: Sorteando e preenchendo as pilhas ---");
        for (int i = 0; i < 100; i++) {
            int numSorteado = random.nextInt(9) + 1; // Gera números de 1 a 9

            if (numSorteado >= 1 && numSorteado <= 3) {
                pilha1.push(numSorteado);
            } else if (numSorteado >= 4 && numSorteado <= 6) {
                pilha2.push(numSorteado);
            } else { // Números 7, 8 ou 9
                pilha3.push(numSorteado);
            }
        }

        // Imprime o estado inicial
        imprimirPilhas("--- Estado após Fase 1 ---", pilha1, pilha2, pilha3);

        // --- Fase 2: Movimentação ---
        System.out.println("--- Fase 2: Sorteando e movendo elementos ---");

        String razaoParada = "Limite de 100 sorteios atingido.";
        boolean pararLoop = false;

        for (int i = 0; i < 100; i++) {
            if (pararLoop) {
                break; // Sai do loop se uma condição de parada foi atingida
            }

            int pilhaDestino = random.nextInt(3) + 1; // Sorteia 1, 2 ou 3
            int v1, v2; // Variáveis para armazenar os valores do topo

            switch (pilhaDestino) {
                case 1:
                    // Destino: Pilha 1. Origem: Pilha 2 e Pilha 3
                    // Verifica se as pilhas de ORIGEM estão vazias ANTES de desempilhar
                    if (pilha2.isEmpty() || pilha3.isEmpty()) {
                        razaoParada = pilha2.isEmpty() ? "A Pilha 2 ficou vazia." : "A Pilha 3 ficou vazia.";
                        pararLoop = true;
                        continue; // Pula para a próxima iteração (que irá parar o loop)
                    }

                    // Desempilha das origens
                    v1 = pilha2.pop();
                    v2 = pilha3.pop();

                    System.out.println("(Sorteio " + (i + 1) + ") Empilhando os números " + v1 + " (P2) e " + v2 + " (P3) na Pilha 1");

                    // Empilha no destino (seguindo a ordem do exemplo: v1 primeiro, v2 no topo)
                    pilha1.push(v1);
                    pilha1.push(v2);
                    break;

                case 2:
                    // Destino: Pilha 2. Origem: Pilha 1 e Pilha 3
                    if (pilha1.isEmpty() || pilha3.isEmpty()) {
                        razaoParada = pilha1.isEmpty() ? "A Pilha 1 ficou vazia." : "A Pilha 3 ficou vazia.";
                        pararLoop = true;
                        continue;
                    }

                    v1 = pilha1.pop();
                    v2 = pilha3.pop();

                    System.out.println("(Sorteio " + (i + 1) + ") Empilhando os números " + v1 + " (P1) e " + v2 + " (P3) na Pilha 2");

                    pilha2.push(v1);
                    pilha2.push(v2);
                    break;

                case 3:
                    // Destino: Pilha 3. Origem: Pilha 1 e Pilha 2
                    if (pilha1.isEmpty() || pilha2.isEmpty()) {
                        razaoParada = pilha1.isEmpty() ? "A Pilha 1 ficou vazia." : "A Pilha 2 ficou vazia.";
                        pararLoop = true;
                        continue;
                    }

                    v1 = pilha1.pop();
                    v2 = pilha2.pop();

                    System.out.println("(Sorteio " + (i + 1) + ") Empilhando os números " + v1 + " (P1) e " + v2 + " (P2) na Pilha 3");

                    pilha3.push(v1);
                    pilha3.push(v2);
                    break;
            }
        }

        // --- Impressão Final ---
        System.out.println("\n--- Fim da Fase 2 ---");
        System.out.println("O programa foi encerrado porque: " + razaoParada);

        imprimirPilhas("\n=== ESTADO FINAL DAS PILHAS ===", pilha1, pilha2, pilha3);
    }

    /**
     * Método auxiliar para imprimir o conteúdo das três pilhas no formato vertical
     * (topo em cima), como solicitado no exemplo.
     *
     * @param titulo Título da seção
     * @param p1 Pilha 1
     * @param p2 Pilha 2
     * @param p3 Pilha 3
     */
    public static void imprimirPilhas(String titulo, Stack<Integer> p1, Stack<Integer> p2, Stack<Integer> p3) {
        System.out.println(titulo);

        // Convertemos a Pilha para um Array (que é [Base, ..., Topo])
        // e imprimimos de trás para frente (Topo -> Base)
        Object[] arr1 = p1.toArray();
        Object[] arr2 = p2.toArray();
        Object[] arr3 = p3.toArray();

        // Pilha 1
        System.out.println("Pilha 1 (" + arr1.length + " itens):");
        if (arr1.length == 0) System.out.println("(Vazia)");
        for (int i = arr1.length - 1; i >= 0; i--) {
            System.out.println(arr1[i]);
        }
        System.out.println("---");

        // Pilha 2
        System.out.println("Pilha 2 (" + arr2.length + " itens):");
        if (arr2.length == 0) System.out.println("(Vazia)");
        for (int i = arr2.length - 1; i >= 0; i--) {
            System.out.println(arr2[i]);
        }
        System.out.println("---");

        // Pilha 3
        System.out.println("Pilha 3 (" + arr3.length + " itens):");
        if (arr3.length == 0) System.out.println("(Vazia)");
        for (int i = arr3.length - 1; i >= 0; i--) {
            System.out.println(arr3[i]);
        }
        System.out.println("----------------------------------------\n");
    }
}