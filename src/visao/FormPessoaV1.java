package visao;

import modelo.Pessoa;
import javax.swing.*;
import java.awt.*;

public class FormPessoaV1 extends JFrame {

    private JTextField txtNumero, txtNome, txtSexo, txtIdade;
    private Pessoa pessoa = new Pessoa();

    public FormPessoaV1() {
        super("Semana 06 - Exercício 01");

        setLayout(new GridLayout(5, 2, 5, 5));

        add(new JLabel("Número:"));
        txtNumero = new JTextField();
        add(txtNumero);

        add(new JLabel("Nome:"));
        txtNome = new JTextField();
        add(txtNome);

        add(new JLabel("Sexo (M/F):"));
        txtSexo = new JTextField();
        add(txtSexo);

        add(new JLabel("Idade:"));
        txtIdade = new JTextField();
        add(txtIdade);

        JPanel painelBotoes = new JPanel(new GridLayout(1, 4, 5, 5));

        JButton btnOK = new JButton("OK");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnMostrar = new JButton("Mostrar");
        JButton btnSair = new JButton("Sair");

        painelBotoes.add(btnOK);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnMostrar);
        painelBotoes.add(btnSair);

        add(painelBotoes);

        btnOK.addActionListener(e -> salvar());
        btnLimpar.addActionListener(e -> limpar());
        btnMostrar.addActionListener(e -> mostrar());
        btnSair.addActionListener(e -> System.exit(0));

        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void salvar() {
        try {
            String sexo = txtSexo.getText().trim().toUpperCase();
            if (!sexo.equals("M") && !sexo.equals("F")) {
                JOptionPane.showMessageDialog(this, "Digite M ou F!");
                return;
            }

            pessoa.setNumero(Integer.parseInt(txtNumero.getText()));
            pessoa.setNome(txtNome.getText());
            pessoa.setSexo(sexo);
            pessoa.setIdade(Integer.parseInt(txtIdade.getText()));

            JOptionPane.showMessageDialog(this, "Dados salvos!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void limpar() {
        txtNumero.setText("");
        txtNome.setText("");
        txtSexo.setText("");
        txtIdade.setText("");
    }

    private void mostrar() {
        JOptionPane.showMessageDialog(this, pessoa.toString());
    }
}
