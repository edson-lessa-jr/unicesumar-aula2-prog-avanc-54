package br.com.exemplos;
// Define o pacote (namespace) da classe. A estrutura de diretórios deve refletir isso:
// src/br/com/exemplos/CalculadoraSwitch.java

import java.util.Locale;
import java.util.Scanner;
// Importa as classes usadas para internacionalização (Locale) e leitura de entrada (Scanner).

public class CalculadoraSwitch {

    // Método utilitário chamado pelo menu (Main). Não usamos 'main' aqui para manter
    // os exemplos integrados em um único programa com navegação por menu.
    public static void run(Scanner sc) {
        // Define o Locale padrão como US para garantir que o separador decimal seja o ponto (.).
        // Isso evita problemas ao digitar "3.5" em sistemas cujo padrão seria "3,5".
        // OBS: altera o default global do processo; alternativamente, poderíamos usar:
        // sc.useLocale(Locale.US); para afetar apenas o Scanner recebido.
        Locale.setDefault(Locale.US);

        System.out.println("\n--- Calculadora ---");
        // Mensagem de cabeçalho da funcionalidade.

        // Lê o primeiro operando (double) usando um método auxiliar que valida a entrada.
        double a = lerDouble(sc, "Digite o primeiro número: ");
        // Lê o segundo operando (double) com validação de entrada.
        double b = lerDouble(sc, "Digite o segundo número: ");

        // Solicita a operação. Ex.: +, -, *, /
        System.out.print("Operação (+, -, *, /): ");
        String opStr = sc.nextLine().trim(); // Lê a linha inteira e remove espaços nas pontas.

        // Validação simples: se o usuário apenas apertou ENTER.
        if (opStr.isEmpty()) {
            System.out.println("Operação não informada.");
            return; // Sai do método 'run' e volta ao menu.
        }

        // Pega o primeiro caractere digitado para identificar a operação.
        char op = opStr.charAt(0);

        double resultado; // Variável que receberá o resultado da operação, quando aplicável.

        // Estrutura de seleção (switch) com ramos explícitos para cada operação.
        // Cada 'case' termina com 'break' para evitar a "passagem completa" (fall-through).
        switch (op) {
            case '+':
                resultado = a + b; // Soma
                System.out.println("Resultado: " + resultado);
                break;

            case '-':
                resultado = a - b; // Subtração
                System.out.println("Resultado: " + resultado);
                break;

            case '*':
                resultado = a * b; // Multiplicação
                System.out.println("Resultado: " + resultado);
                break;

            case '/':
                // Antes de dividir, valida se o divisor é zero para evitar erro aritmético.
                if (b == 0) {
                    System.out.println("Erro: divisão por zero não é permitida.");
                } else {
                    resultado = a / b; // Divisão
                    System.out.println("Resultado: " + resultado);
                }
                break;

            default:
                // Para qualquer caractere que não seja +, -, * ou /.
                System.out.println("Operação inválida. Use +, -, * ou /.");
        }
        // OBS: não fechamos o Scanner aqui, pois ele é gerenciado pelo método chamador (Main).
        // Fechar o Scanner que usa System.in dentro de um método utilitário pode impedir leituras futuras no programa.
    }

    // Método auxiliar para ler um double com tratamento de erro.
    // Mantém o usuário em um loop até que ele digite um número válido.
    private static double lerDouble(Scanner sc, String prompt) {
        while (true) { // Laço de repetição até obter uma entrada válida.
            System.out.print(prompt);          // Exibe a mensagem (sem quebra de linha).
            String linha = sc.nextLine().trim(); // Lê a linha completa e remove espaços extras.

            try {
                // Converte o texto digitado para double.
                // Respeita o Locale atual (definido no início do run).
                return Double.parseDouble(linha);
            } catch (NumberFormatException e) {
                // Se a conversão falhar (letra, símbolo inválido etc.), informa e repete.
                System.out.println("Valor inválido. Tente novamente.");
            }
        }
    }
}
