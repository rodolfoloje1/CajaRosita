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

public class Ejercicio01 implements ActionListener {

	private JFrame frame;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextField txtPrecio;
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
					Ejercicio01 window = new Ejercicio01();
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
	public Ejercicio01() {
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
		
		lblNewLabel = new JLabel("Precio");
		lblNewLabel.setBounds(32, 26, 46, 14);
		frame.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(32, 55, 46, 14);
		frame.getContentPane().add(lblNewLabel_1);
		
		txtPrecio = new JTextField();
		txtPrecio.setBounds(89, 23, 86, 20);
		frame.getContentPane().add(txtPrecio);
		txtPrecio.setColumns(10);
		
		txtCantidad = new JTextField();
		txtCantidad.setBounds(89, 52, 86, 20);
		frame.getContentPane().add(txtCantidad);
		txtCantidad.setColumns(10);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(297, 26, 89, 23);
		frame.getContentPane().add(btnProcesar);
		
		btnBorrar = new JButton("Limpiar");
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
	
	// Variables Globales del ejercicio - commit
	double precio, importeCompra, importeDescuento, importePagar;
	int cantidad;
	
	protected  void do_btnProcesar_actionPerformed(ActionEvent e) {
		
		obtenerDatosPantalla();
		calcularImporteCompra();
		calcularDescuento();
		calcularImportePagar();
		imprimirResultado();
	}
	protected  void do_btnBorrar_actionPerformed(ActionEvent e) {
	}
	
	void obtenerDatosPantalla()
	{
		precio = Double.parseDouble(txtPrecio.getText());
		cantidad = Integer.parseInt(txtCantidad.getText());
	}
	
	void calcularImporteCompra()
	{
		importeCompra = precio * cantidad;
	}
	
	void calcularDescuento()
	{
		importeDescuento = importeCompra * 0.10;
	}
	
	void calcularImportePagar()
	{
		importePagar = importeCompra - importeDescuento;
	}
	
	void imprimirResultado() {
		
		textArea.setText("RESULTADOS \n\n");
		textArea.append("Precio a Pagar: " + importePagar);
	}
}
