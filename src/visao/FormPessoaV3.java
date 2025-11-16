package visao;

import modelo.Pessoa;
import javax.swing.*;
import java.awt.*;

public class FormPessoaV3 extends JFrame {

    private JTextField txtNumero, txtNome, txtIdade;
    private JRadioButton rbM, rbF;
    private Pessoa pessoa = new Pessoa();

    public FormPessoaV3() {
        super("Exercício - Versão 03 (RadioButton)");

        setLayout(new GridLayout(5, 2, 5, 5));

        add(new JLabel("Número:"));
        txtNumero = new JTextField();
        add(txtNumero);

        add(new JLabel("Nome:"));
        txtNome = new JTextField();
        add(txtNome);

        add(new JLabel("Sexo:"));
        JPanel painelSexo = new JPanel(new FlowLayout());
        rbM = new JRadioButton("M");
        rbF = new JRadioButton("F");

        ButtonGroup grp = new ButtonGroup();
        grp.add(rbM);
        grp.add(rbF);

        painelSexo.add(rbM);
        painelSexo.add(rbF);
        add(painelSexo);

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

        setSize(420, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void salvar() {
        try {
            String sexo = rbM.isSelected() ? "M" :
                          rbF.isSelected() ? "F" : "";

            if (sexo.equals("")) {
                JOptionPane.showMessageDialog(this, "Selecione M ou F!");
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
        rbM.setSelected(false);
        rbF.setSelected(false);
        txtIdade.setText("");
    }

    private void mostrar() {
        JOptionPane.showMessageDialog(this, pessoa.toString());
    }
}
