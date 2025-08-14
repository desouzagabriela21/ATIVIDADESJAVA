package Exercicios;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EtchedBorder;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.AbstractListModel;
import java.awt.event.ActionListener;
import java.util.Iterator;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class ExercicioMenu {

	private JFrame frmPrincipal;
	private JTextField txtDigiteMensagem;
	private JTable table;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JTextField txtMasculinoFeminino;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ExercicioMenu window = new ExercicioMenu();
					window.frmPrincipal.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public ExercicioMenu() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmPrincipal = new JFrame();
		frmPrincipal.setBounds(100, 100, 613, 473);
		frmPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmPrincipal.getContentPane().setLayout(null);
		
		JLabel lblDigiteMensagem = new JLabel("Digite uma mensagem:");
		lblDigiteMensagem.setBounds(10, 84, 114, 14);
		frmPrincipal.getContentPane().add(lblDigiteMensagem);
		
		txtDigiteMensagem = new JTextField();
		txtDigiteMensagem.setBounds(10, 103, 223, 20);
		frmPrincipal.getContentPane().add(txtDigiteMensagem);
		txtDigiteMensagem.setColumns(10);
		
		JButton btnMostrarMensagem = new JButton("Mostrar mensagem");
		btnMostrarMensagem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
			JOptionPane.showMessageDialog(null, txtDigiteMensagem.getText());
			}
		});
		btnMostrarMensagem.setBounds(10, 134, 181, 23);
		frmPrincipal.getContentPane().add(btnMostrarMensagem);
		
		JPanel panel = new JPanel();
		panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel.setBounds(10, 168, 577, 221);
		frmPrincipal.getContentPane().add(panel);
		panel.setLayout(null);
		
		JCheckBox ckbJornal = new JCheckBox("Jornal");
		ckbJornal.setBounds(6, 7, 97, 23);
		panel.add(ckbJornal);
		
		JCheckBox ckbRevista = new JCheckBox("Revista");
		ckbRevista.setBounds(6, 33, 97, 23);
		panel.add(ckbRevista);
		
		JCheckBox ckbCD = new JCheckBox("CD/DVD");
		ckbCD.setBounds(6, 59, 97, 23);
		panel.add(ckbCD);
		
		JButton btnItensSelecionados = new JButton("Itens Selecionados");
		btnItensSelecionados.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        StringBuilder itens = new StringBuilder();

		        if (ckbJornal.isSelected()) {
		            itens.append("Jornal, ");
		        }
		        if (ckbRevista.isSelected()) {
		            itens.append("Revista, ");
		        }
		        if (ckbCD.isSelected()) {
		            itens.append("CD/DVD, ");
		        }

		        // Remove a última vírgula e espaço, se houver
		        if (itens.length() > 0) {
		            itens.setLength(itens.length() - 2);
		        } else {
		            itens.append("Nenhum item selecionado");
		        }

		        JOptionPane.showMessageDialog(null, itens.toString());
		    }
		});


		btnItensSelecionados.setBounds(109, 33, 135, 23);
		panel.add(btnItensSelecionados);
		
		JRadioButton rbtMasculino = new JRadioButton("Maculino");
		buttonGroup.add(rbtMasculino);
		rbtMasculino.setBounds(6, 128, 109, 23);
		panel.add(rbtMasculino);
		
		JRadioButton rbtFeminino = new JRadioButton("Feminino");
		buttonGroup.add(rbtFeminino);
		rbtFeminino.setBounds(6, 154, 109, 23);
		panel.add(rbtFeminino);
		
		txtMasculinoFeminino = new JTextField();
		txtMasculinoFeminino.setBounds(121, 128, 135, 75);
		panel.add(txtMasculinoFeminino);
		txtMasculinoFeminino.setColumns(10);
		
		JButton btnInserir = new JButton("Inserir");
		btnInserir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(rbtMasculino.isSelected()) {
					txtMasculinoFeminino.setText("Masculino");
				}
				if(rbtFeminino.isSelected()) {
					txtMasculinoFeminino.setText("Feminino");
				}
			}
		});
		btnInserir.setBounds(6, 184, 97, 23);
		panel.add(btnInserir);
		
		JList list = new JList();
		list.setModel(new AbstractListModel() {
			String[] values = new String[] {"Teclado", "Mouse", "Monitor", "CPU"};
			public int getSize() {
				return values.length;
			}
			public Object getElementAt(int index) {
				return values[index];
			}
		});
		list.setBounds(342, 7, 97, 170);
		panel.add(list);
		
		JList list_2 = new JList();
		list_2.setBounds(459, 7, 97, 170);
		panel.add(list_2);
		
		JButton btnConfirma = new JButton("Confirma");
		btnConfirma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		        DefaultListModel dlm = new DefaultListModel(); 
		        
		        list_2.setModel(dlm);
		        
		        list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		        
		        for (Iterator it = list.getSelectedValuesList().iterator(); it.hasNext();) {
		            
		            String itemSelecionado = (String) it.next();
		            
		            if (!dlm.contains(itemSelecionado)) {
		                dlm.addElement(itemSelecionado);
		            }
		        }
			}
		});
		btnConfirma.setBounds(401, 184, 97, 23);
		panel.add(btnConfirma);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null},
				{null, null},
				{null, null},
				{null, null},
			},
			new String[] {
				"C\u00F3digo", "Nome"
			}
		) {
			Class[] columnTypes = new Class[] {
				Integer.class, String.class
			};
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		table.setBounds(356, 59, 231, 64);
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(356, 21, 231, 102);
		
		frmPrincipal.getContentPane().add(scrollPane);
		
		JComboBox comboBox = new JComboBox();
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
        		if(comboBox.getSelectedItem() == "Roxo") {
        			table.setBackground(new Color(216, 219, 252));
        		}
        		if(comboBox.getSelectedItem() == "Branco") {
        			table.setBackground(new Color(255, 255, 255));
        		}   

			}
		});
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Selecione uma cor para a tabela", "Branco", "Roxo"}));
		comboBox.setBounds(366, 134, 221, 22);
		frmPrincipal.getContentPane().add(comboBox);
		
		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSair.setBounds(490, 400, 97, 23);
		frmPrincipal.getContentPane().add(btnSair);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBounds(0, 0, 597, 22);
		frmPrincipal.getContentPane().add(menuBar);
		
		JMenu mnNewMenu = new JMenu("Arquivo");
		menuBar.add(mnNewMenu);
		
		JCheckBox ckbAbrirMensagem = new JCheckBox("Abrir mensagem ");
		ckbAbrirMensagem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(null, txtDigiteMensagem.getText());
			}
		});
		mnNewMenu.add(ckbAbrirMensagem);
		
		JCheckBox ckbCartao = new JCheckBox("Abrir Cartão de Visita");
		ckbCartao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cartaoVisita cv = new cartaoVisita();
        		cv.setVisible(true);
			}
		});
		mnNewMenu.add(ckbCartao);
		
		JMenu mnNewMenu_1 = new JMenu("Ajuda");
		menuBar.add(mnNewMenu_1);
	}
}
