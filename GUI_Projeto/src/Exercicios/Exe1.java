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

public class Exe1 {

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
					Exe1 window = new Exe1();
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
	public Exe1() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmCalculadora = new JFrame();
		frmCalculadora.setTitle("Calculadora");
		frmCalculadora.getContentPane().setBackground(new Color(54, 54, 54));
		frmCalculadora.getContentPane().setForeground(new Color(0, 0, 0));
		frmCalculadora.setBounds(100, 100, 450, 300);
		frmCalculadora.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmCalculadora.getContentPane().setLayout(null);
		
		JLabel lblN1 = new JLabel("Numero 1:");
		lblN1.setForeground(new Color(255, 255, 255));
		lblN1.setBounds(102, 75, 89, 14);
		frmCalculadora.getContentPane().add(lblN1);
		
		JLabel lblN2 = new JLabel("Número 2:");
		lblN2.setForeground(new Color(255, 255, 255));
		lblN2.setBounds(102, 120, 89, 14);
		frmCalculadora.getContentPane().add(lblN2);
		
		txt1 = new JTextField();
		txt1.setForeground(new Color(255, 255, 255));
		txt1.setBackground(new Color(41, 41, 41));
		txt1.setBounds(217, 72, 86, 20);
		frmCalculadora.getContentPane().add(txt1);
		txt1.setColumns(10);
		
		txt2 = new JTextField();
		txt2.setForeground(new Color(255, 255, 255));
		txt2.setBackground(new Color(41, 41, 41));
		txt2.setBounds(217, 117, 86, 20);
		frmCalculadora.getContentPane().add(txt2);
		txt2.setColumns(10);
		
		JButton btnNewButton = new JButton("Calcular soma");
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(new Color(255, 128, 0));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double num1, num2, soma;
				
				num1 = Double.parseDouble(txt1.getText().trim());
				num2 = Double.parseDouble(txt2.getText().trim());
				
            	soma = num1 + num2;
            	
            	JOptionPane.showMessageDialog(null, "Resultado: "+ soma, "Soma", 1);
				
			}
		});
		btnNewButton.setBounds(127, 168, 142, 20);
		frmCalculadora.getContentPane().add(btnNewButton);
	}
}
