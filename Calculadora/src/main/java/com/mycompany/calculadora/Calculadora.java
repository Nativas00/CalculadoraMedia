package com.mycompany.calculadora;

import javax.swing.*; // Importando a biblioteca de interface gráfica
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ProvaUniversidade {
    protected double nota1;
    protected double nota2;
    
    public ProvaUniversidade(double nota1, double nota2) {
        this.nota1 = nota1;
        this.nota2 = nota2;
    }
    
    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }
}

class ProvaUCB extends ProvaUniversidade {
    public ProvaUCB(double nota1, double nota2) {
        super(nota1, nota2);
    }
    
    public boolean aprovado() {
        return calcularMedia() >= 7;
    }
}

// A classe Calculadora agora herda de JFrame (uma janela)
public class Calculadora extends JFrame {
    
    // Componentes da interface
    private JTextField campoNota1;
    private JTextField campoNota2;
    private JButton botaoCalcular;

    public Calculadora() {
        // 1. Configurações básicas da janela
        setTitle("Calculadora de Notas UCB");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centraliza a janela na tela
        setLayout(new GridLayout(3, 2, 10, 10)); // Grid com 3 linhas, 2 colunas e margens

        // 2. Criando os componentes (Textos, Caixas de Inserção e Botão)
        JLabel labelNota1 = new JLabel(" Primeira Nota:");
        campoNota1 = new JTextField();
        
        JLabel labelNota2 = new JLabel(" Segunda Nota:");
        campoNota2 = new JTextField();
        
        botaoCalcular = new JButton("Calcular");

        // 3. Adicionando os componentes na janela
        add(labelNota1);
        add(campoNota1);
        add(labelNota2);
        add(campoNota2);
        add(new JLabel("")); // Espaço vazio apenas para alinhar o botão à direita
        add(botaoCalcular);

        // 4. Dizendo ao botão o que fazer quando for clicado
        botaoCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularResultado();
            }
        });
    }

    // Método que roda quando clicamos no botão
    private void calcularResultado() {
        try {
            // Pega o texto digitado, troca vírgula por ponto (para evitar erros) e converte para double
            double nota1 = Double.parseDouble(campoNota1.getText().replace(",", "."));
            double nota2 = Double.parseDouble(campoNota2.getText().replace(",", "."));

            // Instancia o objeto com as notas digitadas
            ProvaUCB aluno = new ProvaUCB(nota1, nota2);

            // Monta a mensagem de resultado
            String mensagem = "Média: " + aluno.calcularMedia() + "\n";
            if (aluno.aprovado()) {
                mensagem += "Situação: APROVADO";
            } else {
                mensagem += "Situação: REPROVADO";
            }

            // Exibe um pop-up com o resultado final
            JOptionPane.showMessageDialog(this, mensagem, "Resultado", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            // Caso o usuário deixe o campo vazio ou digite letras
            JOptionPane.showMessageDialog(this, "Por favor, digite apenas números válidos.", "Erro de Digitação", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // Inicia a interface gráfica
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Calculadora().setVisible(true);
            }
        });
    }
}