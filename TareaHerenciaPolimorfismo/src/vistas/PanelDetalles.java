package vistas;

import javax.swing.*;
import java.awt.*;
import main.MainFrame;

public class PanelDetalles extends JPanel{
	private MainFrame frame;
	public PanelDetalles(MainFrame frame) {
		this.frame = frame;
		setLayout(null);
		
		JLabel lbltitulo = new JLabel("Casa Playa");
		lbltitulo.setBounds(425, 13, 117, 21);
		add(lbltitulo);
		
		JLabel lblubi = new JLabel("Ubicación: Chelem");
		lblubi.setBounds(371, 100, 134, 14);
		add(lblubi);
		
		JLabel lbltipo = new JLabel("Tipo: Casa Playa");
		lbltipo.setBounds(371, 80, 134, 14);
		add(lbltipo);
		
		JLabel lblhuespedes = new JLabel("Huéspedes : 5");
		lblhuespedes.setBounds(371, 120, 101, 14);
		add(lblhuespedes);
		
		JLabel lblhabitaciones = new JLabel("Habitaciones : 3");
		lblhabitaciones.setBounds(371, 60, 82, 14);
		add(lblhabitaciones);
		
		JLabel lblbaños = new JLabel("Baños: 2");
		lblbaños.setBounds(371, 140, 82, 14);
		add(lblbaños);
		
		JLabel lbldescrip = new JLabel("<html>Descripción: El alojamiento perfecto para relajarse y disfrutar del estilo de vida playero! La terraza delantera es muy amplia y cuenta con una variedad de sillas y mesas para descansar y disfrutar de la playa. La piscina privada está frente al mar y tiene impresionantes vistas al mar. La casa es ideal para familias, en un solo nivel y equipada con todo lo necesario para que estas sean las vacaciones de tu vida.");
		lbldescrip.setBounds(371, 160, 224, 189);
		add(lbldescrip);
		
		JButton btnselecfechas = new JButton("Seleccionar Fechas");
		btnselecfechas.setBounds(371, 360, 171, 23);
		add(btnselecfechas);
		
		JLabel lblImagenGrande = new JLabel();
		lblImagenGrande.setBounds(20,20,300,200);
		add(lblImagenGrande);
		
		JPanel panelGaleria = new JPanel();
		panelGaleria.setLayout(new FlowLayout(FlowLayout.LEFT));
		panelGaleria.setPreferredSize(new Dimension(500, 80));
		
		JScrollPane scroll = new JScrollPane(panelGaleria);
		scroll.setBounds(20,230,300,100);
		
		scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		add(scroll);
		String base = "C:/Users/ferna/git/repository/TareaHerenciaPolimorfismo/src/img/";
		String [] rutas = {
				base + "img1.png", base + "img2.png", base + "img3.png", base + "img4.png", base + "img5.png"
		};
		for (String ruta : rutas) {
			ImageIcon icon = new ImageIcon(ruta);
			JLabel mini = new JLabel (new ImageIcon(icon.getImage().getScaledInstance(80,60, Image.SCALE_SMOOTH)));
			
			mini.addMouseListener(new java.awt.event.MouseAdapter() {
				public void mouseClicked(java.awt.event.MouseEvent e) {
					lblImagenGrande.setIcon(new ImageIcon(icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
					
				}
			});
		panelGaleria.add(mini);
		ImageIcon iconInicial = new ImageIcon(base + "img1.png");
		lblImagenGrande.setIcon(new ImageIcon(iconInicial.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
		}
		}
	}

