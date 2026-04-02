import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculadora extends JFrame {
    
    
    
//    🧪 Como usar:

//      new Calculadora(Calculadora.TEMA_CLARO);

//      new Calculadora(Calculadora.TEMA_ESCURO);

//      new Calculadora(Calculadora.TEMA_CYBERPUNK);

//      new Calculadora(); usa tema claro
    
    

    private final JPanel painelPrincipal = new JPanel(new BorderLayout());

    private final JTextField tela = new JTextField(20);

    private final JPanel painelCentral = new JPanel(new GridLayout(3, 3, 10, 10)), painelNorte = new JPanel(new FlowLayout());

    private final JButton[] botoesNumeros = new JButton[9],

    botoesOperacoes = new JButton[5],

    outrosBotoesOperacoes = new JButton[5];

    private final JPanel painelLeste = new JPanel(new GridLayout(5, 1, 10, 10)),

    painelOeste = new JPanel(new GridLayout(5, 1, 10, 10));

    private final Pattern OPERACAO = Pattern.compile("([0-9.]+)\\s*([+\\-×÷])\\s*([0-9.]+)");

    public static final byte TEMA_CLARO = 0;

    public static final byte TEMA_ESCURO = 1;

    public static final byte TEMA_CYBERPUNK = 2;

    private byte tema;



    private class Coiteiro implements ActionListener {

        private final char acao;

        public Coiteiro(String acaoParametro){ acao = acaoParametro.strip().charAt(0); }

        @Override public void actionPerformed(ActionEvent clique) {

            String textoNaTela = tela.getText();

            if (textoNaTela.contains("=") || textoNaTela.contains("rro")) {

                tela.setText("");

                textoNaTela = "";
            }

            switch (acao) {

                case '=' -> {

                    Matcher matcher = OPERACAO.matcher(textoNaTela);

                    if (matcher.find()) {

                        switch (matcher.group(2)) {

                            case "+" -> tela.setText(textoNaTela + " = " + (Double.parseDouble(matcher.group(1)) + Double.parseDouble(matcher.group(3))));

                            case "-" -> tela.setText(textoNaTela + " = " + (Double.parseDouble(matcher.group(1)) - Double.parseDouble(matcher.group(3))));

                            case "×" -> tela.setText(textoNaTela + " = " + (Double.parseDouble(matcher.group(1)) * Double.parseDouble(matcher.group(3))));

                            case "÷" -> {

                                if (matcher.group(3).equals("0")) tela.setText("Erro: infinitas respostas tecnicamente certas!");

                                else tela.setText(textoNaTela + " = " + (Double.parseDouble(matcher.group(1)) / Double.parseDouble(matcher.group(3))));
                            }
                        }
                    }

                    else { tela.setText("Erro: digite números!"); }
                }

                default -> tela.setText(textoNaTela + acao);
            }
        }
    }



    private void aplicarTema() {

        Color fundo;

        Color texto;

        Color botaoFundo;

        Color botaoTexto;

        switch (tema) {

            case TEMA_ESCURO -> {

                fundo = Color.DARK_GRAY;

                texto = Color.WHITE;

                botaoFundo = new Color(60, 60, 60);

                botaoTexto = Color.WHITE;
            }

            case TEMA_CYBERPUNK -> {

                fundo = Color.BLACK;

                texto = Color.GREEN;

                botaoFundo = new Color(20, 20, 20);

                botaoTexto = Color.CYAN;
            }

            default -> { // TEMA_CLARO

                fundo = Color.LIGHT_GRAY;

                texto = Color.BLACK;

                botaoFundo = Color.WHITE;

                botaoTexto = Color.BLACK;
            }
        }



        // Tela

        tela.setBackground(fundo);

        tela.setForeground(texto);



        // Painéis

        painelPrincipal.setBackground(fundo);

        painelCentral.setBackground(fundo);

        painelLeste.setBackground(fundo);

        painelOeste.setBackground(fundo);

        painelNorte.setBackground(fundo);



        // Botões números

        for (JButton b : botoesNumeros) {

            b.setBackground(botaoFundo);

            b.setForeground(botaoTexto);
        }



        // Botões de operações

        for (JButton b: botoesOperacoes) {

            b.setBackground(botaoFundo);

            b.setForeground(botaoTexto);
        }

        for (JButton b: outrosBotoesOperacoes) {

            b.setBackground(botaoFundo);

            b.setForeground(botaoTexto);
        }
    }



    public Calculadora() { this(TEMA_CLARO); }

    public Calculadora(byte tema) {

        this.tema = tema;

        setTitle("Calculadora");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setSize(600, 400);



        // PAINEL NORTE

        tela.setEditable(false);

        tela.setHorizontalAlignment(JTextField.RIGHT);

        tela.setBackground(Color.GRAY);

        tela.setForeground(Color.WHITE);

        painelNorte.add(tela);

        painelPrincipal.add(painelNorte, BorderLayout.NORTH);



        // PAINEL CENTRAL

        painelCentral.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (int i = 0; i < 9; i++) {

            String numero = String.valueOf(i + 1);

            botoesNumeros[i] = new JButton(numero);

            botoesNumeros[i].addActionListener(new Coiteiro(numero));

            painelCentral.add(botoesNumeros[i]);
        }

        painelPrincipal.add(painelCentral, BorderLayout.CENTER);



        // PAINEL LESTE

        painelLeste.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));

        String[] simbolosOperacoes = {"+", "-", "×", "÷", "="};

        for (int i = 0; i < 5; i++) {

            botoesOperacoes[i] = new JButton(simbolosOperacoes[i]);

            botoesOperacoes[i].addActionListener(new Coiteiro(simbolosOperacoes[i]));

            painelLeste.add(botoesOperacoes[i]);
        }

        painelPrincipal.add(painelLeste, BorderLayout.EAST);



        // PAINEL OESTE

        painelOeste.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));

        String[] ultimosSimbolos = {"0", ".", "Mod", "Tirar último digitado", "Limpar tela toda"};

        for (int i = 0; i < 5; i++) {

            outrosBotoesOperacoes[i] = new JButton(ultimosSimbolos[i]);

            outrosBotoesOperacoes[i].addActionListener(new Coiteiro(ultimosSimbolos[i]));

            painelOeste.add(outrosBotoesOperacoes[i]);
        }

        painelPrincipal.add(painelOeste, BorderLayout.WEST);



        aplicarTema();

        add(painelPrincipal);
    }
}