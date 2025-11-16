package visao;

import modelo.Pessoa;
import javax.swing.*;
import java.awt.*;

public class FormPessoaV2 extends JFrame {

    private JTextField txtNumero, txtNome, txtIdade;
    private JComboBox<String> cbSexo;
    private Pessoa pessoa = new Pessoa();

    public FormPessoaV2() {
        super("Exercício - Versão 02 (JComboBox)");

        setLayout(new GridLayout(5, 2, 5, 5));

        add(new JLabel("Número:"));
        txtNumero = new JTextField();
        add(txtNumero);

        add(new JLabel("Nome:"));
        txtNome = new JTextField();
        add(txtNome);

        add(new JLabel("Sexo:"));
        cbSexo = new JComboBox<>(new String[]{"M", "F"});
        add(cbSexo);

        add(new JLabel("Idade:"));
        txtIdade = new JTextField();
        add(txtIdade);

        JPanel botoes = new JPanel(new GridLayout(1, 4, 5, 5));

        JButton btnOK = new JButton("OK");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnMostrar = new JButton("Mostrar");
        JButton btnSair = new JButton("Sair");

        botoes.add(btnOK);
        botoes.add(btnLimpar);
        botoes.add(btnMostrar);
        botoes.add(btnSair);

        add(botoes);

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
            pessoa.setNumero(Integer.parseInt(txtNumero.getText()));
            pessoa.setNome(txtNome.getText());
            pessoa.setSexo(cbSexo.getSelectedItem().toString());
            pessoa.setIdade(Integer.parseInt(txtIdade.getText()));

            JOptionPane.showMessageDialog(this, "Dados salvos!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void limpar() {
        txtNumero.setText("");
        txtNome.setText("");
        txtIdade.setText("");
    }

    private void mostrar() {
        JOptionPane.showMessageDialog(this, pessoa.toString());
    }
}
