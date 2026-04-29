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

public class VentanaDetalles extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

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
		
		JLabel lbltitulo = new JLabel("Casa Playa");
		lbltitulo.setBounds(425, 13, 117, 21);
		getContentPane().add(lbltitulo);
		
		JLabel lblubi = new JLabel("Ubicación: Chelem");
		lblubi.setBounds(371, 100, 134, 14);
		getContentPane().add(lblubi);
		
		JLabel lbltipo = new JLabel("Tipo: Casa Playa");
		lbltipo.setBounds(371, 80, 134, 14);
		getContentPane().add(lbltipo);
		
		JLabel lblhuespedes = new JLabel("Huéspedes : 5");
		lblhuespedes.setBounds(371, 120, 101, 14);
		getContentPane().add(lblhuespedes);
		
		JLabel lblhabitaciones = new JLabel("Habitaciones : 3");
		lblhabitaciones.setBounds(371, 60, 101, 14);
		getContentPane().add(lblhabitaciones);
		
		JLabel lblbaños = new JLabel("Baños: 2");
		lblbaños.setBounds(371, 140, 82, 14);
		getContentPane().add(lblbaños);
		
		JLabel lbldescrip = new JLabel("<html>Descripción: El alojamiento perfecto para relajarse y disfrutar del estilo de vida playero! La terraza delantera es muy amplia y cuenta con una variedad de sillas y mesas para descansar y disfrutar de la playa. La piscina privada está frente al mar y tiene impresionantes vistas al mar. La casa es ideal para familias, en un solo nivel y equipada con todo lo necesario para que estas sean las vacaciones de tu vida.");
		lbldescrip.setBounds(371, 160, 224, 189);
		getContentPane().add(lbldescrip);
		
		JButton btnselecfechas = new JButton("Seleccionar Fechas");
		btnselecfechas.setBounds(371, 360, 171, 23);
		getContentPane().add(btnselecfechas);
		
		JLabel lblImagenGrande = new JLabel();
		lblImagenGrande.setBounds(20,20,300,200);
		getContentPane().add(lblImagenGrande);
		
		JPanel panelGaleria = new JPanel();
		panelGaleria.setLayout(new FlowLayout(FlowLayout.LEFT));
		panelGaleria.setPreferredSize(new Dimension(500, 80));
		
		JScrollPane scroll = new JScrollPane(panelGaleria);
		scroll.setBounds(20,230,300,100);
		
		scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		getContentPane().add(scroll);
		
		String [] rutas = {
				"/img/img1.png", "/img/img2.png", "/img/img3.png", "/img/img4.png", "/img/img5.png"
		};
		for (String ruta : rutas) {
			ImageIcon icon = new ImageIcon(getClass().getResource(ruta));
			JLabel mini = new JLabel (new ImageIcon(icon.getImage().getScaledInstance(80,60, Image.SCALE_SMOOTH)));
			
			mini.addMouseListener(new java.awt.event.MouseAdapter() {
				public void mouseClicked(java.awt.event.MouseEvent e) {
					lblImagenGrande.setIcon(new ImageIcon(icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
					
				}
			});
		panelGaleria.add(mini);
		ImageIcon iconInicial = new ImageIcon(getClass().getResource("/img/img1.png"));
		lblImagenGrande.setIcon(new ImageIcon(iconInicial.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
		}
		}
	}


