package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class Ejercicio03 implements ActionListener {

	private JFrame frame;
	private JLabel lblNewLabel;
	private JTextField txtCantidad;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio03 window = new Ejercicio03();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio03() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Cantidad");
		lblNewLabel.setBounds(32, 59, 46, 14);
		frame.getContentPane().add(lblNewLabel);
		
		txtCantidad = new JTextField();
		txtCantidad.setBounds(99, 56, 86, 20);
		frame.getContentPane().add(txtCantidad);
		txtCantidad.setColumns(10);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(297, 26, 89, 23);
		frame.getContentPane().add(btnProcesar);
		
		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(297, 55, 89, 23);
		frame.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(32, 97, 364, 139);
		frame.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		lblModelos = new JLabel("Modelos");
		lblModelos.setBounds(32, 30, 46, 14);
		frame.getContentPane().add(lblModelos);
		
		cbModelos = new JComboBox();
		cbModelos.setModel(new DefaultComboBoxModel(new String[] {"Sherman", "Faguo", "Aldo", "Suburban"}));
		cbModelos.setBounds(99, 26, 86, 22);
		frame.getContentPane().add(cbModelos);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrar) {
			do_btnBorrar_actionPerformed(e);
		}
		if (e.getSource() == btnProcesar) {
			do_btnProcesar_actionPerformed(e);
		}
	}
	
	
	private JLabel lblModelos;
	private JComboBox cbModelos;
		
	protected  void do_btnProcesar_actionPerformed(ActionEvent e) {
	
		// Declaracion de variables
				int modelo, cantidad;
				double precio;
				
				// Ingreso de datos
				modelo = cbModelos.getSelectedIndex();
				cantidad = Integer.parseInt(txtCantidad.getText());
				
				// Proceso de calculo
				precio = obtenerPrecio(modelo);
				
				// Salida de resultados
	}
	
	
	double obtenerPrecio(int posicion) {
		double precio;
		
		if(posicion==0) {
			precio = 120;
		} else if(posicion==1) {
			precio = 95;
		} else if(posicion==2) {
			precio = 150;
		} else {
			precio = 80;
		}
		
		return precio;
	}
	
	
	
	protected  void do_btnBorrar_actionPerformed(ActionEvent e) {
		txtCantidad.setText("");
		textArea.setText("");
		txtCantidad.requestFocus();
		
	}
	
	}
