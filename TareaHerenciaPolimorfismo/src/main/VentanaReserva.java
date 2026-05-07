package main;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class VentanaReserva extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Propiedad propiedad;
	private JLabel lblnombreprop;
	private JLabel lblprecio;
	private JLabel lblcaracteristicas;
	private JLabel lblmonto;
	private JLabel lblimagenprop;
	private JTextField textFieldnoches;
	private JTextField textFieldhuespedes;
	private JButton btncalcular;
	private JButton btnreserva;
	private JLabel lblextra;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaReserva frame = new VentanaReserva();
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
	public VentanaReserva() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 692, 570);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblimagenprop = new JLabel("");
		lblimagenprop.setBounds(10, 11, 286, 170);
		contentPane.add(lblimagenprop);
		
		lblnombreprop = new JLabel("aca va Nombre de la propiedad");
		lblnombreprop.setBounds(350, 60, 210, 14);
		contentPane.add(lblnombreprop);
		
		lblprecio = new JLabel("aca va precio xnoche");
		lblprecio.setBounds(350, 80, 142, 14);
		contentPane.add(lblprecio);
		
		lblcaracteristicas = new JLabel("aca va Caracteristica");
		lblcaracteristicas.setForeground(new Color(0, 0, 0));
		lblcaracteristicas.setBounds(350, 100, 197, 14);
		contentPane.add(lblcaracteristicas);
		
		JLabel lblnoches = new JLabel("Noches:");
		lblnoches.setBounds(53, 243, 46, 14);
		contentPane.add(lblnoches);
		
		JLabel lblhuespedes = new JLabel("Huéspedes:");
		lblhuespedes.setBounds(53, 285, 63, 14);
		contentPane.add(lblhuespedes);
		
		JLabel lbltotal = new JLabel("Total:");
		lbltotal.setBounds(53, 344, 46, 14);
		contentPane.add(lbltotal);
		
		lblmonto = new JLabel("$0");
		lblmonto.setBounds(117, 344, 46, 14);
		contentPane.add(lblmonto);
		
		btncalcular = new JButton("Calcular");
		btncalcular.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int noches = Integer.parseInt(textFieldnoches.getText());
				int huespedes = Integer.parseInt(textFieldhuespedes.getText());
				double total = propiedad.calcularPrecio(noches, huespedes);
				lblmonto.setText("$" + total);
			}
		});
		btncalcular.setBounds(101, 409, 89, 23);
		contentPane.add(btncalcular);
		
		btnreserva = new JButton("Reservar");
		btnreserva.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int noches = Integer.parseInt(textFieldnoches.getText());
				int huespedes = Integer.parseInt(textFieldhuespedes.getText());
				double total = propiedad.calcularPrecio(noches,  huespedes);
				
				VentanaConfirmacion ventana = new VentanaConfirmacion(propiedad,noches,huespedes,total);
				ventana.setVisible(true);
				
			}
		});
		btnreserva.setBounds(254, 409, 89, 23);
		contentPane.add(btnreserva);
		
		textFieldnoches = new JTextField();
		textFieldnoches.setBounds(121, 240, 86, 20);
		contentPane.add(textFieldnoches);
		textFieldnoches.setColumns(10);
		
		textFieldhuespedes = new JTextField();
		textFieldhuespedes.setBounds(121, 282, 86, 20);
		contentPane.add(textFieldhuespedes);
		textFieldhuespedes.setColumns(10);
		
		lblextra = new JLabel("");
		lblextra.setForeground(new Color(80, 219, 77));
		lblextra.setBounds(350, 120, 257, 14);
		contentPane.add(lblextra);

	}
	public VentanaReserva (Propiedad propiedad) {
		this();
		this.propiedad = propiedad;
		lblnombreprop.setText(propiedad.getNombre());
		lblprecio.setText("$" + propiedad.getPrecioBase() + "X Noche");
		if (propiedad instanceof CasaPlaya) {
			CasaPlaya casa = (CasaPlaya) propiedad;
			lblcaracteristicas.setText(casa.getCaracteristica().getNombre() + ": " + casa.getCaracteristica().getValor());
			if (casa.getCaracteristica().getValor() == 50) {
				ImageIcon icon = (new ImageIcon(getClass().getResource("/img/img1.png")));
				lblimagenprop.setIcon(new ImageIcon(icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
			}
			else {
				ImageIcon icon = (new ImageIcon(getClass().getResource("/img/imgcasaplaya.jpg")));
				lblimagenprop.setIcon(new ImageIcon(icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
				lblextra.setText("Casa a 20 metros del mar +100 por noche");
			}
		}
		if (propiedad instanceof Departamento) { 
			Departamento depa = (Departamento) propiedad;
			lblcaracteristicas.setText(depa.getCaracteristica().getNombre() + ": " + depa.getCaracteristica().getValor());
			if (depa.getCaracteristica().getValor() == 1) {
				ImageIcon icon = (new ImageIcon(getClass().getResource("/img/imgdepa.jpg")));
				lblimagenprop.setIcon(new ImageIcon(icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
			}
			else {
				ImageIcon icon = (new ImageIcon(getClass().getResource("/img/imgdepa2.png")));
				lblimagenprop.setIcon(new ImageIcon(icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
				lblextra.setText("Depa con balcón +1000 por noche");
			}
		}
		if (propiedad instanceof Residencia) {
			Residencia resi = (Residencia) propiedad;
			lblcaracteristicas.setText(resi.getCaracteristica().getNombre() + ": " + resi.getCaracteristica().getValor());
			if (resi.getCaracteristica().getValor() == 3) {
				ImageIcon icon = (new ImageIcon(getClass().getResource("/img/imgresidencia.png")));
				lblimagenprop.setIcon(new ImageIcon(icon.getImage().getScaledInstance(300, 2000, Image.SCALE_SMOOTH)));
			}
			else { 
				ImageIcon icon = (new ImageIcon(getClass().getResource("/img/imgresidencia2.png")));
				lblimagenprop.setIcon(new ImageIcon(icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
				lblextra.setText("Cochera más grande +100 por noche");
			}
		}
	}
}
