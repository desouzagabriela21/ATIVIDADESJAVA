package Exercicios;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class Exe2 {

	private JFrame frmCalculadora;
	private JTextField txt1;
	private JTextField txt2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Exe2 window = new Exe2();
					window.frmCalculadora.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Exe2() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmCalculadora = new JFrame();
		frmCalculadora.setTitle("Calculadora");
		frmCalculadora.getContentPane().setBackground(new Color(59, 59, 59));
		frmCalculadora.setBounds(100, 100, 450, 300);
		frmCalculadora.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmCalculadora.getContentPane().setLayout(null);
		
		JLabel lblN1 = new JLabel("Número 1: ");
		lblN1.setForeground(new Color(255, 255, 255));
		lblN1.setBounds(59, 63, 71, 14);
		frmCalculadora.getContentPane().add(lblN1);
		
		JLabel lblN2 = new JLabel("Número 2:");
		lblN2.setForeground(new Color(255, 255, 255));
		lblN2.setBounds(59, 153, 71, 14);
		frmCalculadora.getContentPane().add(lblN2);
		
		txt1 = new JTextField();
		txt1.setForeground(new Color(255, 255, 255));
		txt1.setBackground(new Color(41, 41, 41));
		txt1.setBounds(120, 60, 86, 20);
		frmCalculadora.getContentPane().add(txt1);
		txt1.setColumns(10);
		
		txt2 = new JTextField();
		txt2.setForeground(new Color(255, 255, 255));
		txt2.setBackground(new Color(41, 41, 41));
		txt2.setColumns(10);
		txt2.setBounds(120, 150, 86, 20);
		frmCalculadora.getContentPane().add(txt2);
		
		JButton btnSoma = new JButton("SOMA");
		btnSoma.setBackground(new Color(255, 128, 0));
		btnSoma.setForeground(new Color(255, 255, 255));
		btnSoma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double num1, num2, soma;
				
				num1 = Double.parseDouble(txt1.getText().trim());
				num2 = Double.parseDouble(txt2.getText().trim());
				
            	soma = num1 + num2;
            	
            	JOptionPane.showMessageDialog(null, "Resultado: "+ soma, "Resultado", 1);
				
			}
		});
		btnSoma.setBounds(284, 59, 111, 20);
		frmCalculadora.getContentPane().add(btnSoma);
		
		JButton btnSubtracao = new JButton("SUBTRAI");
		btnSubtracao.setForeground(new Color(255, 255, 255));
		btnSubtracao.setBackground(new Color(255, 128, 0));
		btnSubtracao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double num1, num2, soma;
				
				num1 = Double.parseDouble(txt1.getText().trim());
				num2 = Double.parseDouble(txt2.getText().trim());
				
            	soma = num1 - num2;
            	
            	JOptionPane.showMessageDialog(null, "Resultado: "+ soma, "Resultado", 1);				
			}
		});
		btnSubtracao.setBounds(284, 90, 111, 20);
		frmCalculadora.getContentPane().add(btnSubtracao);
		
		JButton btnMultiplica = new JButton("MULTIPLICA");
		btnMultiplica.setForeground(new Color(255, 255, 255));
		btnMultiplica.setBackground(new Color(255, 128, 0));
		btnMultiplica.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double num1, num2, soma;
				
				num1 = Double.parseDouble(txt1.getText().trim());
				num2 = Double.parseDouble(txt2.getText().trim());
				
            	soma = num1 * num2;
            	
            	JOptionPane.showMessageDialog(null, "Resultado: "+ soma, "Resultado", 1);
			}
		});
		btnMultiplica.setBounds(284, 119, 111, 20);
		frmCalculadora.getContentPane().add(btnMultiplica);
		
		JButton btnNewButton_2_1 = new JButton("DIVIDE");
		btnNewButton_2_1.setForeground(new Color(255, 255, 255));
		btnNewButton_2_1.setBackground(new Color(255, 128, 0));
		btnNewButton_2_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double num1, num2, soma;
				
				num1 = Double.parseDouble(txt1.getText().trim());
				num2 = Double.parseDouble(txt2.getText().trim());
				
            	soma = num1 / num2;
            	
            	JOptionPane.showMessageDialog(null, "Resultado: "+ soma, "Resultado", 1);
			}
		});
		btnNewButton_2_1.setBounds(284, 150, 111, 20);
		frmCalculadora.getContentPane().add(btnNewButton_2_1);
		
		JButton btnSair = new JButton("Sair");
		btnSair.setBackground(new Color(185, 0, 0));
		btnSair.setForeground(new Color(255, 255, 255));
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSair.setBounds(294, 207, 89, 23);
		frmCalculadora.getContentPane().add(btnSair);
	}

}
