package GUI;

import java.awt.EventQueue;
import javax.swing.*;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Principal {

    static double valorMensal, jurosMensais, anos, total;

    private JFrame frmPrincipal;
    private JTextField txtJuros;
    private JTextField txtAnos;
    private JTextField txtDepositoMensal;
    private JTextField txtTotal;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Principal window = new Principal();
                window.frmPrincipal.setVisible(true);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Principal() {
        initialize();
        
        this.frmPrincipal.setTitle("Teste");
        
    }

    private void initialize() {
        frmPrincipal = new JFrame();
        frmPrincipal.setResizable(false);
        frmPrincipal.setTitle("Poupex");
        frmPrincipal.getContentPane().setBackground(new Color(247, 199, 252));
        frmPrincipal.setBounds(100, 100, 521, 352);
        frmPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmPrincipal.getContentPane().setLayout(null);

        JLabel lbJuros = new JLabel("Juros ao mês %:");
        lbJuros.setBounds(10, 11, 120, 23);
        frmPrincipal.getContentPane().add(lbJuros);

        txtJuros = new JTextField();
        txtJuros.setBounds(142, 11, 180, 23);
        frmPrincipal.getContentPane().add(txtJuros);

        JLabel lbAnos = new JLabel("Num. de anos:");
        lbAnos.setBounds(10, 37, 120, 23);
        frmPrincipal.getContentPane().add(lbAnos);

        txtAnos = new JTextField();
        txtAnos.setBounds(142, 37, 180, 23);
        frmPrincipal.getContentPane().add(txtAnos);

        JLabel lbDepositoMensal = new JLabel("Depósito mensal:");
        lbDepositoMensal.setBounds(10, 63, 120, 23);
        frmPrincipal.getContentPane().add(lbDepositoMensal);

        txtDepositoMensal = new JTextField();
        txtDepositoMensal.setBounds(142, 63, 180, 23);
        frmPrincipal.getContentPane().add(txtDepositoMensal);

        JLabel lbTotal = new JLabel("Total poupado R$:");
        lbTotal.setBounds(10, 89, 120, 23);
        frmPrincipal.getContentPane().add(lbTotal);

        txtTotal = new JTextField();
        txtTotal.setBounds(142, 89, 180, 23);
        txtTotal.setEditable(false);
        frmPrincipal.getContentPane().add(txtTotal);

        JButton btnOk = new JButton("Ok");
        btnOk.setBounds(142, 119, 180, 28);
        frmPrincipal.getContentPane().add(btnOk);
        
 

        btnOk.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    valorMensal = Double.parseDouble(txtDepositoMensal.getText().trim());
                    jurosMensais = Double.parseDouble(txtJuros.getText().trim()) / 100.0; // converte para decimal
                    anos = Double.parseDouble(txtAnos.getText().trim());

                    total = valorMensal * (Math.pow(1 + jurosMensais, anos * 12) - 1) / jurosMensais;

                    txtTotal.setText(String.format("%.2f", total));

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frmPrincipal, "Preencha todos os campos com valores numéricos.", 
                                                  "Erro de entrada", JOptionPane.ERROR_MESSAGE);
                }
            	
            	/*double num1, num2, soma;
            	
            	num1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro número: "));
            	num2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo número: "));
            	
            	soma = num1 + num2;
            	
            	JOptionPane.showMessageDialog(null, "Resultado: "+ soma, "Soma", 1);*/
            
            }
        });
    }
}
