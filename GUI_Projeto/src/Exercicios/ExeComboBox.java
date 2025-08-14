package Exercicios;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;

public class ExeComboBox {

	private JFrame frmCombobox;
	private JTextField txtMontadora;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ExeComboBox window = new ExeComboBox();
					window.frmCombobox.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public ExeComboBox() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmCombobox = new JFrame();
		frmCombobox.getContentPane().setBackground(new Color(213, 217, 223));
		frmCombobox.setTitle("COMBOBOX");
		frmCombobox.setBounds(100, 100, 450, 300);
		frmCombobox.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmCombobox.getContentPane().setLayout(null);
		
		JLabel lblTitulo = new JLabel("Modelos Populares Brasileiros");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblTitulo.setForeground(new Color(0, 0, 255));
		lblTitulo.setBounds(26, 21, 275, 31);
		frmCombobox.getContentPane().add(lblTitulo);
		
		JLabel lblModelo = new JLabel("Modelo:");
		lblModelo.setForeground(new Color(255, 0, 0));
		lblModelo.setBounds(26, 63, 79, 31);
		frmCombobox.getContentPane().add(lblModelo);
		
		JLabel lblMontadora = new JLabel("Montadora");
		lblMontadora.setForeground(new Color(255, 0, 0));
		lblMontadora.setBounds(26, 127, 79, 31);
		frmCombobox.getContentPane().add(lblMontadora);
		
		JComboBox comboBox = new JComboBox();
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(comboBox.getSelectedItem() == "Gol"){
					txtMontadora.setText("Volkswagem");
				}
				if(comboBox.getSelectedItem() == "Corsa"){
					txtMontadora.setText("Chevroler");
				}
				if(comboBox.getSelectedItem() == "Palio"){
					txtMontadora.setText("Fiat");
				}	
				if(comboBox.getSelectedItem() == "--"){
					txtMontadora.setText(" ");
				}
				
			}
		});
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"--","Gol", "Corsa", "Palio"}));
		comboBox.setBounds(26, 85, 275, 31);
		frmCombobox.getContentPane().add(comboBox);
		
		txtMontadora = new JTextField();
		txtMontadora.setEditable(false);
		txtMontadora.setBounds(26, 151, 275, 31);
		frmCombobox.getContentPane().add(txtMontadora);
		txtMontadora.setColumns(10);
		
		JButton btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtMontadora.setText(" ");
			}
		});
		btnLimpar.setBounds(26, 200, 89, 23);
		frmCombobox.getContentPane().add(btnLimpar);
		
		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSair.setBounds(125, 200, 89, 23);
		frmCombobox.getContentPane().add(btnSair);
	}
}
