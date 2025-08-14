package Exercicios;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.AbstractListModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.Iterator;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import javax.swing.border.BevelBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Exemplos {

	private JFrame frmPrincipal;
	private final ButtonGroup buttonGroup_1 = new ButtonGroup();
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Exemplos window = new Exemplos();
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
	public Exemplos() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmPrincipal = new JFrame();
		frmPrincipal.getContentPane().setBackground(new Color(216, 219, 252));
		frmPrincipal.setBounds(100, 100, 666, 429);
		frmPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmPrincipal.getContentPane().setLayout(null);
		
		JList list = new JList();
		list.setBackground(new Color(156, 163, 255));
		list.setModel(new AbstractListModel() {
			String[] values = new String[] {"Monitor", "Teclado", "Notebook"};
			public int getSize() {
				return values.length;
			}
			public Object getElementAt(int index) {
				return values[index];
			}
		});
		list.setBounds(345, 18, 131, 94);
		frmPrincipal.getContentPane().add(list);
		
		JButton btnAbrir = new JButton("Abrir tela");
        btnAbrir.setToolTipText("Abrir segunda tela");
        btnAbrir.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		segundaTela st = new segundaTela();
        		st.setVisible(true);
        	}
        });
        
		btnAbrir.setBounds(529, 295, 89, 23);
		frmPrincipal.getContentPane().add(btnAbrir);
		
		JList list_2 = new JList();
		list_2.setBackground(new Color(156, 163, 255));
		list_2.setBounds(487, 18, 131, 94);
		frmPrincipal.getContentPane().add(list_2);
		
		JButton btnConfirmar = new JButton("Confirmar");
		btnConfirmar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		     
		        // 	Quando clicar no botão, o item da lista 1 vai para a lista 2
		    	
		        // Cria um novo modelo de lista (estrutura que armazena os elementos da JList)
		        DefaultListModel dlm = new DefaultListModel(); 
		        
		        // Define esse novo modelo como o modelo da lista_2
		        list_2.setModel(dlm);
		        
		        // Define que a lista 1 permite seleção múltipla (vários itens ao mesmo tempo)
		        list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		        
		        // Percorre todos os itens atualmente selecionados na lista 1
		        for (Iterator it = list.getSelectedValuesList().iterator(); it.hasNext();) {
		            
		            // Pega o próximo item selecionado e converte para String
		            String itemSelecionado = (String) it.next();
		            
		            // Verifica se o item ainda não existe na lista 2
		            if (!dlm.contains(itemSelecionado)) {
		                
		                // Adiciona o item no modelo da lista 2
		                dlm.addElement(itemSelecionado);
		            }
		        }
		    }
		});
		
		btnConfirmar.setBounds(432, 123, 101, 23);
		frmPrincipal.getContentPane().add(btnConfirmar);
		
		JComboBox comboBox = new JComboBox();
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

	        		if(comboBox.getSelectedItem() == "Roxo") {
	        			frmPrincipal.getContentPane().setBackground(new Color(216, 219, 252));
	        		}
	        		if(comboBox.getSelectedItem() == "Rosa") {
	        			frmPrincipal.getContentPane().setBackground(new Color(247, 199, 252));
	        		}   
			}
		});
		
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Roxo", "Rosa"}));
		comboBox.setBounds(487, 342, 131, 22);
		frmPrincipal.getContentPane().add(comboBox);
		
		JPanel panel_2 = new JPanel();
		panel_2.setLayout(null);
		panel_2.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel_2.setBackground(new Color(156, 163, 248));
		panel_2.setBounds(35, 18, 165, 88);
		frmPrincipal.getContentPane().add(panel_2);
		
		JRadioButton rbtPraia = new JRadioButton("Praia");
		buttonGroup_1.add(rbtPraia);
		rbtPraia.setBackground(new Color(156, 163, 248));
		rbtPraia.setBounds(6, 7, 70, 23);
		panel_2.add(rbtPraia);
		
		JRadioButton rbtCampo = new JRadioButton("Campo");
		buttonGroup_1.add(rbtCampo);
		rbtCampo.setBackground(new Color(156, 163, 248));
		rbtCampo.setBounds(78, 7, 70, 23);
		panel_2.add(rbtCampo);
		
		JButton btnSelecionar = new JButton("Selecione");
		btnSelecionar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(rbtPraia.isSelected() == true) {
					JOptionPane.showMessageDialog(null, "A praia foi selecionada");
				}
				if(rbtCampo.isSelected() == true) {
					JOptionPane.showMessageDialog(null, "O campo foi selecionado");
				}
			}
		});
		btnSelecionar.setBounds(45, 123, 130, 23);
		frmPrincipal.getContentPane().add(btnSelecionar);
		
		JPanel panel_2_1 = new JPanel();
		panel_2_1.setLayout(null);
		panel_2_1.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel_2_1.setBackground(new Color(156, 163, 248));
		panel_2_1.setBounds(35, 242, 165, 122);
		frmPrincipal.getContentPane().add(panel_2_1);
		
		JCheckBox ckbInstagram = new JCheckBox("Instagram");
		ckbInstagram.setBackground(new Color(156, 163, 255));
		ckbInstagram.setBounds(0, 7, 97, 23);
		panel_2_1.add(ckbInstagram);
		
		JCheckBox cbkYoutube = new JCheckBox("Youtube");
		cbkYoutube.setBackground(new Color(156, 163, 255));
		cbkYoutube.setBounds(0, 33, 97, 23);
		panel_2_1.add(cbkYoutube);
		
		JCheckBox ckbTikTok = new JCheckBox("TikTok");
		ckbTikTok.setBackground(new Color(156, 163, 255));
		ckbTikTok.setBounds(0, 59, 97, 23);
		panel_2_1.add(ckbTikTok);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
			},
			new String[] {
				"ID", "Nome", "Idade", "Email"
			}
		) {
			Class[] columnTypes = new Class[] {
				Integer.class, String.class, Integer.class, String.class
			};
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		table.setBounds(270, 284, 171, 80);
		
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(248, 242, 215, 122);
		
		frmPrincipal.getContentPane().add(scrollPane);
		

	}
}
