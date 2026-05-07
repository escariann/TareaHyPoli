package main;

import java.awt.Dimension;

import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VentanaDetalles extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	private Propiedad propiedad;
	private JLabel lbltitulo;
	private JLabel lbltipo;
	private JLabel lblhuespedes;
	private JLabel lblubi;
	private JLabel lblhabitaciones;
	private JLabel lblbaños;
	private JLabel lbldescrip;
	private JLabel lblCaracteristica;
	private JLabel lblImagenGrande;
	private JPanel panelGaleria;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaDetalles frame = new VentanaDetalles();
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
	public VentanaDetalles() {
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 670, 477);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		getContentPane().setLayout(null);
		
		lbltitulo = new JLabel("Casa Playa");
		lbltitulo.setBounds(425, 13, 117, 21);
		getContentPane().add(lbltitulo);
		
		lblubi = new JLabel("Ubicación: Chelem");
		lblubi.setBounds(371, 100, 134, 14);
		getContentPane().add(lblubi);
		
		lbltipo = new JLabel("Tipo: Casa Playa");
		lbltipo.setBounds(371, 80, 134, 14);
		getContentPane().add(lbltipo);
		
		lblhuespedes = new JLabel("Huéspedes : 5");
		lblhuespedes.setBounds(371, 120, 101, 14);
		getContentPane().add(lblhuespedes);
		
		lblhabitaciones = new JLabel("Habitaciones : 3");
		lblhabitaciones.setBounds(371, 60, 101, 14);
		getContentPane().add(lblhabitaciones);
		
		lblbaños = new JLabel("Baños: 2");
		lblbaños.setBounds(371, 140, 82, 14);
		getContentPane().add(lblbaños);
		
		lblCaracteristica = new JLabel ("");
		lblCaracteristica.setBounds(371, 160, 200, 14);
		getContentPane().add(lblCaracteristica);
		
		
		lbldescrip = new JLabel("");
		lbldescrip.setBounds(371, 157, 230, 80);
		getContentPane().add(lbldescrip);
		
		JButton btnselecfechas = new JButton("Seleccionar Fechas");
		btnselecfechas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VentanaReserva ventana = new VentanaReserva(propiedad);
				ventana.setVisible(true);
			}
		});
		btnselecfechas.setBounds(371, 360, 171, 23);
		getContentPane().add(btnselecfechas);
		
		lblImagenGrande = new JLabel();
		lblImagenGrande.setBounds(20,20,300,200);
		getContentPane().add(lblImagenGrande);
		
		panelGaleria = new JPanel();
		panelGaleria.setLayout(new FlowLayout(FlowLayout.LEFT));
		panelGaleria.setPreferredSize(new Dimension(500, 80));
		
		JScrollPane scroll = new JScrollPane(panelGaleria);
		scroll.setBounds(20,230,300,100);
		
		scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		getContentPane().add(scroll);
	}
		public void cargarImagenes(String[] rutas) {
			panelGaleria.removeAll();
			for (String ruta : rutas) {
				ImageIcon icon = new ImageIcon(getClass().getResource(ruta));
				JLabel mini = new JLabel(new ImageIcon(icon.getImage().getScaledInstance(80, 60, Image.SCALE_SMOOTH)));
				mini.addMouseListener(new java.awt.event.MouseAdapter() {
					public void mouseClicked(java.awt.event.MouseEvent e) {
						lblImagenGrande.setIcon(new ImageIcon(icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
					}
				});
				panelGaleria.add(mini); } 
			ImageIcon iconInicial= new ImageIcon(getClass().getResource(rutas[0]));
			lblImagenGrande.setIcon(new ImageIcon(iconInicial.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
			panelGaleria.revalidate();
			panelGaleria.repaint();
			}
	public VentanaDetalles (Propiedad propiedad) {
		this();
		this.propiedad = propiedad;
		lbltitulo.setText(propiedad.getNombre());
		lbltipo.setText("Tipo: " + propiedad.getNombre());
		lblhuespedes.setText("Huéspedes: " + propiedad.getHuespedes());
		
		if (propiedad instanceof CasaPlaya) {
			lblubi.setText("Ubicación: Chelem");
			lblhabitaciones.setText("Habitaciones: 3");
			lblbaños.setText("Baños: 2");
			CasaPlaya casa = (CasaPlaya) propiedad;
			lblCaracteristica.setText(casa.getCaracteristica().getNombre() + ": " + casa.getCaracteristica().getValor());
			lbldescrip.setText("<html>Casa frente al mar ideal para vacaciones y descanso.</html>");
			String [] rutas;
			if (casa.getCaracteristica().getValor() == 50) {
				rutas = new String [] {
						"/img/img1.png", "/img/img2.png", "/img/img3.png", "/img/img4.png", "/img/img5.png"};
			}
			else { rutas= new String [] {
					"/img/imgcasaplaya.jpg", "/img/imgcasap_1.png", "/img/imgcasap_2.png"};
				}
			cargarImagenes(rutas);
			}
		
		if (propiedad instanceof Departamento) {
			lblubi.setText("Ubicación: Mérida");
			lblhabitaciones.setText("Habitaciones: 2");
			lblbaños.setText("Baños: 1");
			Departamento depa = (Departamento) propiedad;
			lblCaracteristica.setText(depa.getCaracteristica().getNombre() + ": " + depa.getCaracteristica().getValor());
			lbldescrip.setText("<html>Departamento moderno ubicado cerca del centro.</html>");
			String [] rutas;
			if (depa.getCaracteristica().getValor() ==1) {
				rutas = new String [] {
						"/img/imgdepa.jpg", "/img/imgdepa_1.png", "/img/imgdepa_2.png", "/img/imgdepa_3.png", "/img/imgdepa_4.png"};
			}
			else { 
				rutas = new String [] {
						"/img/imgdepa2.png", "/img/imgdepa2_1.png", "/img/imgdepa2_2.png", "/img/imgdepa2_3.png", "/img/imgdepa2_4.png"};
				}
			cargarImagenes(rutas);
			}
		
		if (propiedad instanceof Residencia) {
			lblubi.setText("Ubicación: Montebello");
			lblhabitaciones.setText("Habitaciones: 4");
			lblbaños.setText("Baños: 3");
			Residencia resi = (Residencia) propiedad;
			lblCaracteristica.setText(resi.getCaracteristica().getNombre() + ": " + resi.getCaracteristica().getValor());
			lbldescrip.setText("<html>Hermosa Residencia cerca de la naturaleza ideal para relajarse.</html>");
			String [] rutas;
			if (resi.getCaracteristica().getValor() == 3) {
				rutas = new String [] {
						"/img/imgresidencia.png","/img/imgresidencia_1.png","/img/imgresidencia_2.png", "/img/imgresidencia_3.png", "/img/imgresidencia_4.png"};
				}
			else {
				rutas = new String [] {
						"/img/imgresidencia2.png", "/img/imgresidencia2_1.png", "/img/imgresidencia2_2.png", "/img/imgresidencia2_3.png"};
				}
			cargarImagenes(rutas);
			}
		}
	}
	


