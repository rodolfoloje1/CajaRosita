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

public class Ejercicio02 implements ActionListener {

	private JFrame frame;
	private JLabel lblNewLabel;
	private JTextField txtImporte;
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
					Ejercicio02 window = new Ejercicio02();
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
	public Ejercicio02() {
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
		
		lblNewLabel = new JLabel("Importe");
		lblNewLabel.setBounds(32, 26, 46, 14);
		frame.getContentPane().add(lblNewLabel);
		
		txtImporte = new JTextField();
		txtImporte.setBounds(89, 23, 86, 20);
		frame.getContentPane().add(txtImporte);
		txtImporte.setColumns(10);
		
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
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrar) {
			do_btnBorrar_actionPerformed(e);
		}
		if (e.getSource() == btnProcesar) {
			do_btnProcesar_actionPerformed(e);
		}
	}
	
	// Variables Globales
	double importe, sueldoBruto, descuentoAFP, sueldoNeto;
		
	protected  void do_btnProcesar_actionPerformed(ActionEvent e) {
	
		obtenerImporte();
		obtenerSueldoBruto();
		obtenerDescuentoAFP();
		obtenerSueldoNeto();
		imprimir();
	}
	protected  void do_btnBorrar_actionPerformed(ActionEvent e) {
		txtImporte.setText("");
		textArea.setText("");
		txtImporte.requestFocus();
		
	}
	
	void obtenerImporte()
	{
		importe = Double.parseDouble(txtImporte.getText());
		
	}
	
	void obtenerDescuentoAFP() {
		descuentoAFP= sueldoBruto * 0.10;
				
	}
	
	void obtenerSueldoNeto() {
		sueldoNeto= sueldoBruto - descuentoAFP;
	}
	
	void obtenerSueldoBruto()
	{
		double sueldoBasico, comision;
		
		sueldoBasico= 1200.00;
		comision = importe * 0.08;
		
		sueldoBruto= sueldoBasico + comision;
	}
	
	
	void imprimir() {

		textArea.setText("RESULTADOS \n\n");
		
		textArea.append("Sueldo Bruto: " + sueldoBruto + "\n");
		textArea.append("descuentoAFP: " + descuentoAFP + "\n");
		textArea.append("Sueldo Neto: " + sueldoNeto );
	}

}
