package br.com.exemplos;
// Declara o "pacote" (namespace) onde esta classe vive.
// A estrutura de pastas do projeto deve refletir isso: src/br/com/exemplos/Main.java

import java.util.Scanner;
// Importa a classe Scanner, usada para ler dados do teclado (System.in).

public class Main {
    // Classe pública que contém o ponto de entrada da aplicação.

    public static void main(String[] args) {
        // Método main: ponto de entrada de qualquer aplicação Java.
        // 'String[] args' recebe argumentos de linha de comando, se houver.

        Scanner sc = new Scanner(System.in);
        // Cria um Scanner vinculado à entrada padrão (teclado).
        // Permite ler texto digitado pelo usuário.

        while (true) {
            // Laço "infinito" para manter o menu sendo exibido até o usuário escolher sair.
            // O término ocorre quando retornamos do método (case "0").

            System.out.println("\n=== Menu de Exemplos ===");
            // println imprime a string e quebra a linha ao final.
            // O "\n" inicial insere uma linha em branco antes do título do menu.

            System.out.println("1) Calculadora com switch");
            System.out.println("2) Numeros pares de 0 a 20 (for/continue)");
            System.out.println("0) Sair");
            System.out.print("Escolha: ");
            // print (sem ln) mantém o cursor na mesma linha para a digitação do usuário.

            String opcao = sc.nextLine().trim();
            // Lê a linha completa digitada (até pressionar Enter) e remove espaços nas pontas.
            // Usar String aqui evita tratar NumberFormatException caso o usuário digite letras.
            // Também evita problemas de "pulo" de leitura que acontecem misturando nextInt/nextLine.

            switch (opcao) { // Estrutura de seleção múltipla baseada no valor de 'opcao'.
                case "1":
                    // Caso o usuário digite "1", executamos o exemplo da calculadora.
                    CalculadoraSwitch.run(sc);
                    break;
                // 'break' encerra este 'case' e impede a "passagem completa" (fall-through)
                // para os próximos casos do switch.

                case "2":
                    // Caso o usuário digite "2", executamos o exemplo dos números pares.
                    ParesComFor.run();
                    break;

                case "0":
                    // Opção para encerrar o programa.
                    System.out.println("Até mais!");
                    sc.close();
                    // Fecha o Scanner (e a stream subjacente). Como vamos encerrar o programa,
                    // é seguro fechar aqui. Em apps maiores, cuidado ao fechar System.in.
                    return;
                // 'return' sai do método main, encerrando a aplicação.

                default:
                    // Para qualquer valor diferente de "0", "1" ou "2".
                    System.out.println("Opção inválida.");
                    // O loop while(true) continua e o menu é mostrado novamente.
            }
        }
    }
}
