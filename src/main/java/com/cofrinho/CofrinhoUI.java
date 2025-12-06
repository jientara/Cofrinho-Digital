package com.cofrinho;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Interface gráfica simples para interagir com o Cofrinho sem burocracia.
 * - Escolha o tipo de moeda, informe o valor e clique em "Inserir".
 * - Selecione um item na lista e clique em "Remover Selecionado" para retirar.
 * - Clique em "Mostrar Total" para ver o total em Reais.
 */
public class CofrinhoUI {

    private Cofrinho cofrinho = new Cofrinho();
    private DefaultListModel<String> listModel = new DefaultListModel<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CofrinhoUI().createAndShowGui());
    }

    private void createAndShowGui() {
        JFrame frame = new JFrame("Cofrinho Digital - UI Simples");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(520, 360);
        frame.setLayout(new BorderLayout(8, 8));

        // Top: inputs
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        String[] tipos = {"Real", "Dólar", "Euro"};
        JComboBox<String> comboTipo = new JComboBox<>(tipos);
        JTextField campoValor = new JTextField(8);
        JButton botaoInserir = new JButton("Inserir");
        top.add(new JLabel("Tipo:"));
        top.add(comboTipo);
        top.add(new JLabel("Valor:"));
        top.add(campoValor);
        top.add(botaoInserir);

        frame.add(top, BorderLayout.NORTH);

        // Center: lista
        JList<String> lista = new JList<>(listModel);
        JScrollPane scroll = new JScrollPane(lista);
        frame.add(scroll, BorderLayout.CENTER);

        // Right: ações
        JPanel right = new JPanel(new GridLayout(0, 1, 6, 6));
        JButton botaoRemover = new JButton("Remover Selecionado");
        JButton botaoTotal = new JButton("Mostrar Total");
        right.add(botaoRemover);
        right.add(botaoTotal);
        frame.add(right, BorderLayout.EAST);

        // Ações dos botões
        botaoInserir.addActionListener(e -> {
            String tipo = (String) comboTipo.getSelectedItem();
            String texto = campoValor.getText().trim();
            double valor;
            try {
                valor = Double.parseDouble(texto);
                if (valor <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Valor inválido. Digite um número positivo (ex: 1.50).",
                        "Entrada inválida", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Moeda m;
            switch (tipo) {
                case "Dólar": m = new Dolar(valor); break;
                case "Euro": m = new Euro(valor); break;
                default: m = new Real(valor); break;
            }

            cofrinho.adicionar(m);
            listModel.addElement(m.toString());
            campoValor.setText("");
        });

        botaoRemover.addActionListener(e -> {
            int idx = lista.getSelectedIndex();
            if (idx == -1) {
                JOptionPane.showMessageDialog(frame, "Selecione uma moeda na lista para remover.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            if (cofrinho.removerPorIndice(idx)) {
                listModel.remove(idx);
            } else {
                JOptionPane.showMessageDialog(frame, "Não foi possível remover a moeda selecionada.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        botaoTotal.addActionListener(e -> {
            double total = cofrinho.totalConvertido();
            JOptionPane.showMessageDialog(frame, String.format("Total convertido para Reais: R$ %.2f", total), "Total (R$)", JOptionPane.INFORMATION_MESSAGE);
        });

        // Exibe a janela
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
