package main;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VentanaConfirmacion extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblpropiedad;
	private JLabel lblnoches;
	private JLabel lblhuespedes;
	private JLabel lbltotal;
	private JButton btnfinalizar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaConfirmacion frame = new VentanaConfirmacion();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaConfirmacion() {
	
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 569, 572);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblmensaje = new JLabel("               ¡Reserva realizada!");
		lblmensaje.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		lblmensaje.setBackground(new Color(240, 240, 240));
		lblmensaje.setBounds(143, 64, 264, 36);
		contentPane.add(lblmensaje);
		
		lblpropiedad = new JLabel("aca va propiedad");
		lblpropiedad.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		lblpropiedad.setBounds(55, 123, 316, 42);
		contentPane.add(lblpropiedad);
		
		lblnoches = new JLabel("aca va noches");
		lblnoches.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		lblnoches.setBounds(55, 187, 136, 42);
		contentPane.add(lblnoches);
		
		lblhuespedes = new JLabel("aca va huespedes");
		lblhuespedes.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		lblhuespedes.setBounds(55, 240, 136, 42);
		contentPane.add(lblhuespedes);
		
		lbltotal = new JLabel("aca va total");
		lbltotal.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		lbltotal.setBounds(55, 293, 136, 42);
		contentPane.add(lbltotal);
		
		btnfinalizar = new JButton("Finalizar");
		btnfinalizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnfinalizar.setFont(new Font("Tw Cen MT", Font.PLAIN, 15));
		btnfinalizar.setBounds(237, 396, 116, 47);
		contentPane.add(btnfinalizar);

	}
	public VentanaConfirmacion(Propiedad propiedad, int noches, int huespedes, double total) {
		this();
		lblpropiedad.setText("Propiedad: " + propiedad.getNombre());
		lblnoches.setText("Noches: " + noches);
		lblhuespedes.setText("Huéspedes: " + huespedes);
		lbltotal.setText("Total: $" + total); 

}
}
