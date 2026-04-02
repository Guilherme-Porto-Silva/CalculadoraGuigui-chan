# 🧮 Calculadora em Java (Swing)

Uma calculadora simples desenvolvida em Java utilizando Swing, com suporte a múltiplos temas visuais.

## ✨ Funcionalidades

- Operações básicas:

  - Adição (+)

  - Subtração (-)

  - Multiplicação (×)

  - Divisão (÷)

- Entrada de números decimais

- Interface gráfica com botões

- Validação básica de erros (ex: divisão por zero)

- Sistema de temas

## 🎨 Temas disponíveis

A calculadora suporta três temas diferentes:

| Tema        | Descrição |
|------------|----------|
| Claro      | Visual padrão com fundo claro |
| Escuro     | Interface mais confortável para ambientes com pouca luz |
| Cyberpunk  | Estilo inspirado em terminais futuristas (cores neon) |

## 🧱 Estrutura

O projeto é baseado em:

- `JFrame` para a janela principal

- `JPanel` para organização dos componentes

- `JButton` para entrada de dados

- `JTextField` como visor da calculadora

- `ActionListener` para capturar eventos

## 🚀 Como executar

1. Clone o repositório:

git clone https://github.com/seu-usuario/sua-calculadora.git

2. Abra o projeto em uma IDE Java (IntelliJ, Eclipse, etc.)

3. Compile e execute a classe principal:

Calculadora.java

🎛️ Como escolher o tema

A calculadora recebe um parâmetro no construtor para definir o tema:

new Calculadora(); // Tema claro (padrão)

new Calculadora(Calculadora.TEMA_ESCURO);

new Calculadora(Calculadora.TEMA_CYBERPUNK);
🧠 Lógica de funcionamento

A aplicação utiliza expressões simples no formato:

número operador número

Exemplo:

5 + 3

Essas expressões são interpretadas com o uso de expressões regulares (Pattern e Matcher).

⚠️ Limitações

Suporte apenas para operações com dois operandos

Não há precedência de operadores (ex: não resolve 2 + 3 × 4 corretamente)

Não possui histórico de operações

🛠️ Possíveis melhorias

Suporte a expressões mais complexas

Histórico de cálculos

Interface mais responsiva

Animações e efeitos visuais (especialmente para o tema cyberpunk 👀)

Teclado físico como entrada

📄 Licença

Este projeto é livre para uso e modificação.

Feito com ☕ e alguns bugs domados na marra.