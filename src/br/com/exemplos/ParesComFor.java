package br.com.exemplos;
// Pacote da classe. A estrutura de diretórios deve refletir isso:
// src/br/com/exemplos/ParesComFor.java

public class ParesComFor {

    // Método utilitário chamado pelo menu principal (Main).
    public static void run() {
        System.out.println("\n--- Pares de 0 a 20 ---");
        // Cabeçalho da funcionalidade. "\n" insere uma linha em branco antes.

        // Laço 'for' no padrão: inicialização; condição; atualização (inc/dec).
        // i inicia em 0; o laço roda enquanto i <= 20; a cada iteração i é incrementado em 1.
        for (int i = 0; i <= 20; i++) {           // estrutura do for conforme o livro

            // Operador módulo (%) retorna o resto da divisão por 2.
            // Números ímpares têm resto 1; pares têm resto 0.
            if (i % 2 != 0) {
                continue;                         // “pula” os ímpares: vai direto para a próxima iteração
            }

            // Se chegou aqui, i é par (0, 2, 4, ..., 20). Imprime o valor.
            System.out.println(i);
        }
        // Fim do laço: todos os pares no intervalo [0, 20] foram exibidos.
    }
}
