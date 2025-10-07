# Estruturas Básicas da Linguagem Java

Exemplos didáticos para reforçar **entrada de dados (`Scanner`)**, **seleção (`switch`)**, **laços (`for`)** e **controle de fluxo (`continue`)**:

1. **Calculadora com `switch`**: lê dois números e uma operação (`+`, `-`, `*`, `/`) e imprime o resultado.
2. **Números pares (0 a 20)**: usa `for` e `continue` para pular ímpares.

> Projeto simples, sem dependências externas. Pensado para rodar no terminal (javac/java) ou em IDE (IntelliJ IDEA, Eclipse, VS Code).

---

## Requisitos

* **JDK 17+** (recomendado). Verifique com:

  ```bash
  java -version
  javac -version
  ```
* Um terminal/PowerShell ou uma IDE (IntelliJ/Eclipse/VS Code).

---

## Estrutura do projeto

```
src/
 └─ main/
    └─ java/
       └─ br/
          └─ com/
             └─ exemplos/
                ├─ Main.java                // Menu para escolher os exemplos
                ├─ CalculadoraSwitch.java   // Exemplo 1
                └─ ParesComFor.java         // Exemplo 2
```

---

## Como executar pelo **terminal**

### 1) Clonar o repositório

```bash
git clone https://github.com/<SEU-USUARIO>/<SEU-REPO>.git
cd <SEU-REPO>
```

### 2) Compilar

#### Linux/macOS

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
```

#### Windows (PowerShell)

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out `
  src\main\java\br\com\exemplos\Main.java `
  src\main\java\br\com\exemplos\CalculadoraSwitch.java `
  src\main\java\br\com\exemplos\ParesComFor.java
```

### 3) Executar

```bash
java -cp out br.com.exemplos.Main
```

---

## Como executar pela **IDE (IntelliJ IDEA)**

1. **File ▸ New ▸ Project from Existing Sources…** e selecione a pasta do repositório.
2. Configure o **Project SDK** (JDK 17 ou superior).
3. Marque `src/main/java` como **Source Root** (se necessário).
4. Abra `Main.java` ➜ clique no ícone **Run** ao lado de `public static void main`.

*(No Eclipse/VS Code o processo é similar: importe como projeto Java e rode a classe `br.com.exemplos.Main`.)*

---

## Uso

Ao executar, será mostrado um menu:

```
=== Menu de Exemplos ===
1) Calculadora com switch
2) Numeros pares de 0 a 20 (for/continue)
0) Sair
Escolha:
```

### 1) Calculadora (`switch`)

* Digite `1` no menu.
* Informe dois números e uma operação (`+`, `-`, `*`, `/`).

Exemplo:

```
--- Calculadora ---
Digite o primeiro número: 10.5
Digite o segundo número: 2
Operação (+, -, *, /): /
Resultado: 5.25
```

> Observação: os exemplos usam **ponto** como separador decimal (por padrão é aplicado `Locale.US`). Se o seu sistema usar vírgula, digite `10.5` (e não `10,5`).

### 2) Pares de 0 a 20 (`for` + `continue`)

* Digite `2` no menu.
* Saída esperada:

```
--- Pares de 0 a 20 ---
0
2
4
6
...
20
```

---

## Explicação rápida do código

* **`Main.java`**: mostra o menu, lê a opção com `Scanner` e despacha via `switch`.
* **`CalculadoraSwitch.java`**:

    * Lê dois `double` com validação (tratando `NumberFormatException`).
    * Lê a operação como `String` e usa o **primeiro caractere** (`charAt(0)`).
    * Usa `switch` com `break` para evitar *fall-through* e trata **divisão por zero**.
* **`ParesComFor.java`**:

    * Loop `for (int i = 0; i <= 20; i++)`.
    * Usa `continue` quando `i % 2 != 0` para **pular ímpares**.

---

## Erros comuns e soluções

* **`Error: Could not find or load main class br.com.exemplos.Main`**
  ➜ Rode o `java -cp out br.com.exemplos.Main` **na raiz do projeto** e confira se a pasta `out` foi criada pela compilação.

* **`package br.com.exemplos does not exist` / `cannot find symbol`**
  ➜ Compile **todos os arquivos** mantendo a estrutura de pacotes (use os comandos de compilação acima).

* **Decimais com vírgula não funcionam**
  ➜ Digite números com **ponto** (ex.: `3.14`). O projeto define `Locale.US` para padronizar.

* **Console com acentuação estranha (Windows)**
  ➜ Ajuste a fonte/encoding do terminal ou rode a aplicação em uma IDE (que lida melhor com encoding).

---

## Licença

Livre para uso acadêmico. Cite a fonte e mantenha este README ao reutilizar os exemplos.

---

## Créditos

Exemplos preparados para apoio às aulas de **Programação Avançada (Java)** — Prof. **Edson O. Lessa Junior**.