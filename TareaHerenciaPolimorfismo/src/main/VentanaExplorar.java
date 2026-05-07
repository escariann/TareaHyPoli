package main;

import java.awt.Color;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

public class VentanaExplorar extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaExplorar frame = new VentanaExplorar();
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
	public VentanaExplorar() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 760, 741);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblBuscar = new JLabel("BUSCAR:");
		lblBuscar.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblBuscar.setBackground(new Color(240, 240, 240));
		lblBuscar.setBounds(10, 27, 96, 19);
		contentPane.add(lblBuscar);
		
		JTextField textBUSCAR = new JTextField();
		textBUSCAR.setBounds(104, 27, 125, 19);
		contentPane.add(textBUSCAR);
		textBUSCAR.setColumns(10);
		
		JLabel lblTIPO = new JLabel("TIPO:");
		lblTIPO.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblTIPO.setBackground(UIManager.getColor("Button.background"));
		lblTIPO.setBounds(251, 27, 59, 19);
		contentPane.add(lblTIPO);
		
		JComboBox comboxtipo = new JComboBox();
		comboxtipo.setBounds(320, 27, 140, 20);
		contentPane.add(comboxtipo);
		
		JLabel lblhuesped = new JLabel("HUÉSPEDES:");
		lblhuesped.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblhuesped.setBackground(UIManager.getColor("Button.background"));
		lblhuesped.setBounds(486, 27, 125, 19);
		contentPane.add(lblhuesped);
		
		JComboBox comboxtipo_1 = new JComboBox();
		comboxtipo_1.setBounds(621, 27, 76, 20);
		contentPane.add(comboxtipo_1);
		
		Panel panel = new Panel();
		panel.setForeground(Color.WHITE);
		panel.setBounds(31, 68, 198, 247);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblCasaPlaya = new JLabel("CASA PLAYA ");
		lblCasaPlaya.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblCasaPlaya.setBackground(UIManager.getColor("Button.background"));
		lblCasaPlaya.setBounds(61, 148, 100, 19);
		panel.add(lblCasaPlaya);
		
		JLabel lblPRECIO = new JLabel("$450 / X NOCHE");
		lblPRECIO.setVerticalAlignment(SwingConstants.BOTTOM);
		lblPRECIO.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblPRECIO.setBackground(UIManager.getColor("Button.background"));
		lblPRECIO.setBounds(44, 178, 123, 19);
		panel.add(lblPRECIO);
		
		JButton btndetalles = new JButton("DETALLES ");
		btndetalles.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CasaPlaya casa1 = new CasaPlaya(50);
				VentanaDetalles detalles = new VentanaDetalles(casa1);
				detalles.setVisible(true);
			}
		});
		btndetalles.setBounds(61, 215, 100, 22);
		panel.add(btndetalles);
		
		JLabel lblNewLabel = new JLabel("");
		ImageIcon icon = new ImageIcon(getClass().getResource("/img/img1.png"));
		Image img = icon.getImage().getScaledInstance(128, 128, Image.SCALE_SMOOTH);
		lblNewLabel.setIcon(new ImageIcon(img));
		lblNewLabel.setBounds(44, 10, 128, 128);
		panel.add(lblNewLabel);
		
		Panel panel_1 = new Panel();
		panel_1.setLayout(null);
		panel_1.setForeground(Color.WHITE);
		panel_1.setBounds(262, 68, 198, 247);
		contentPane.add(panel_1);
		
		JLabel lblDepartamento = new JLabel("DEPARTAMENTO");
		lblDepartamento.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblDepartamento.setBackground(UIManager.getColor("Button.background"));
		lblDepartamento.setBounds(40, 149, 127, 19);
		panel_1.add(lblDepartamento);
		
		JLabel lblPRECIO_1 = new JLabel("$550 / X NOCHE");
		lblPRECIO_1.setVerticalAlignment(SwingConstants.BOTTOM);
		lblPRECIO_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblPRECIO_1.setBackground(UIManager.getColor("Button.background"));
		lblPRECIO_1.setBounds(44, 178, 123, 19);
		panel_1.add(lblPRECIO_1);
		
		JButton btndetalles_1 = new JButton("DETALLES ");
		btndetalles_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Departamento depa1 = new Departamento(1);
				VentanaDetalles detalles = new VentanaDetalles(depa1);
				detalles.setVisible(true);
			}
		});
		btndetalles_1.setBounds(61, 215, 100, 22);
		panel_1.add(btndetalles_1);
		
		JLabel lblNewLabel_1 = new JLabel("");
		ImageIcon icon2 = new ImageIcon(getClass().getResource("/img/imgdepa.jpg"));
		Image img2 = icon2.getImage().getScaledInstance(128, 128, Image.SCALE_SMOOTH);
		lblNewLabel_1.setIcon(new ImageIcon(img2));
		lblNewLabel_1.setBounds(44, 10, 128, 128);
		panel_1.add(lblNewLabel_1);
		
		Panel panel_2 = new Panel();
		panel_2.setLayout(null);
		panel_2.setForeground(Color.WHITE);
		panel_2.setBounds(499, 68, 198, 247);
		contentPane.add(panel_2);
		
		JLabel lblResidencia = new JLabel("RESIDENCIA");
		lblResidencia.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblResidencia.setBackground(UIManager.getColor("Button.background"));
		lblResidencia.setBounds(61, 148, 100, 19);
		panel_2.add(lblResidencia);
		
		JLabel lblPRECIO_2 = new JLabel("$650 / X NOCHE");
		lblPRECIO_2.setVerticalAlignment(SwingConstants.BOTTOM);
		lblPRECIO_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblPRECIO_2.setBackground(UIManager.getColor("Button.background"));
		lblPRECIO_2.setBounds(44, 178, 123, 19);
		panel_2.add(lblPRECIO_2);
		
		JButton btndetalles_2 = new JButton("DETALLES ");
		btndetalles_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Residencia resi1 = new Residencia(3);
				VentanaDetalles detalles = new VentanaDetalles(resi1);
				detalles.setVisible(true);
			}
		});
		btndetalles_2.setBounds(61, 215, 100, 22);
		panel_2.add(btndetalles_2);
		
		JLabel lblNewLabel_2 = new JLabel("");
		ImageIcon icon3 = new ImageIcon(getClass().getResource("/img/imgresidencia.png"));
		Image img3 = icon3.getImage().getScaledInstance(128, 128, Image.SCALE_SMOOTH);
		lblNewLabel_2.setIcon(new ImageIcon(img3));
		lblNewLabel_2.setBounds(44, 10, 128, 128);
		panel_2.add(lblNewLabel_2);
		// AAAAAAAAAAA
		
		Panel panel_3 = new Panel();
		panel_3.setLayout(null);
		panel_3.setForeground(Color.WHITE);
		panel_3.setBounds(31, 338, 198, 247);
		contentPane.add(panel_3);
		
		JLabel lblCasaPlaya_1 = new JLabel("CASA PLAYA ");
		lblCasaPlaya_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblCasaPlaya_1.setBackground(UIManager.getColor("Button.background"));
		lblCasaPlaya_1.setBounds(61, 148, 100, 19);
		panel_3.add(lblCasaPlaya_1);
		
		JLabel lblPRECIO_3 = new JLabel("$450 / X NOCHE");
		lblPRECIO_3.setVerticalAlignment(SwingConstants.BOTTOM);
		lblPRECIO_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblPRECIO_3.setBackground(UIManager.getColor("Button.background"));
		lblPRECIO_3.setBounds(44, 178, 123, 19);
		panel_3.add(lblPRECIO_3);
		
		JButton btndetalles_3 = new JButton("DETALLES ");
		btndetalles_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CasaPlaya casa2 = new CasaPlaya(20);
				VentanaDetalles detalles = new VentanaDetalles(casa2);
				detalles.setVisible(true);
			}
		});
		btndetalles_3.setBounds(61, 215, 100, 22);
		panel_3.add(btndetalles_3);
		
		JLabel lblNewLabel_3 = new JLabel("");
		ImageIcon icon4 = new ImageIcon(getClass().getResource("/img/imgcasaplaya.jpg"));
		Image img4 =icon4.getImage().getScaledInstance(128,128,Image.SCALE_SMOOTH);
		lblNewLabel_3.setIcon(new ImageIcon(img4));
		lblNewLabel_3.setBounds(44, 10, 128, 128);
		panel_3.add(lblNewLabel_3);
		
		JLabel lblprecioextra = new JLabel("+100*");
		lblprecioextra.setForeground(new Color(255, 94, 94));
		lblprecioextra.setBounds(86, 200, 46, 14);
		panel_3.add(lblprecioextra);
		// AAAAAAAAAAA
		// EEEEEEEEEEE
		Panel panel_4 = new Panel();
		panel_4.setLayout(null);
		panel_4.setForeground(Color.WHITE);
		panel_4.setBounds(262, 338, 198, 247);
		contentPane.add(panel_4);
		
		JLabel lblDepartamento_1 = new JLabel("DEPARTAMENTO");
		lblDepartamento_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblDepartamento_1.setBackground(UIManager.getColor("Button.background"));
		lblDepartamento_1.setBounds(40, 149, 127, 19);
		panel_4.add(lblDepartamento_1);
		
		JLabel lblPRECIO_4 = new JLabel("$550 / X NOCHE");
		lblPRECIO_4.setVerticalAlignment(SwingConstants.BOTTOM);
		lblPRECIO_4.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblPRECIO_4.setBackground(UIManager.getColor("Button.background"));
		lblPRECIO_4.setBounds(44, 178, 123, 19);
		panel_4.add(lblPRECIO_4);
		
		JButton btndetalles_4 = new JButton("DETALLES ");
		btndetalles_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Departamento depa2 = new Departamento(2);
				VentanaDetalles detalles = new VentanaDetalles(depa2);
				detalles.setVisible(true);
			}
		});
		btndetalles_4.setBounds(61, 215, 100, 22);
		panel_4.add(btndetalles_4);
		
		JLabel lblNewLabel_4 = new JLabel("");
		ImageIcon icon5 = new ImageIcon(getClass().getResource("/img/imgdepa2.png"));
		Image img5 = icon5.getImage().getScaledInstance(128,128,Image.SCALE_SMOOTH);
		lblNewLabel_4.setIcon(new ImageIcon(img5));
		lblNewLabel_4.setBounds(44, 10, 128, 128);
		panel_4.add(lblNewLabel_4);
		
		JLabel lblprecioextra_1 = new JLabel("+100*");
		lblprecioextra_1.setForeground(new Color(255, 94, 94));
		lblprecioextra_1.setBounds(86, 200, 46, 14);
		panel_4.add(lblprecioextra_1);
		//EEEEEEEEEEEE
		
		//TTTTTTTTT
		Panel panel_5 = new Panel();
		panel_5.setLayout(null);
		panel_5.setForeground(Color.WHITE);
		panel_5.setBounds(499, 338, 198, 247);
		contentPane.add(panel_5);
		
		JLabel lblResidencia_1 = new JLabel("RESIDENCIA");
		lblResidencia_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblResidencia_1.setBackground(UIManager.getColor("Button.background"));
		lblResidencia_1.setBounds(61, 148, 100, 19);
		panel_5.add(lblResidencia_1);
		
		JLabel lblPRECIO_5 = new JLabel("$650 / X NOCHE");
		lblPRECIO_5.setVerticalAlignment(SwingConstants.BOTTOM);
		lblPRECIO_5.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblPRECIO_5.setBackground(UIManager.getColor("Button.background"));
		lblPRECIO_5.setBounds(44, 178, 123, 19);
		panel_5.add(lblPRECIO_5);
		
		JButton btndetalles_2_1 = new JButton("DETALLES ");
		btndetalles_2_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Residencia resi2 = new Residencia(5);
				VentanaDetalles detalles = new VentanaDetalles(resi2);
				detalles.setVisible(true);
			}
		});
		btndetalles_2_1.setBounds(61, 215, 100, 22);
		panel_5.add(btndetalles_2_1);
		
		JLabel lblNewLabel_5 = new JLabel("");
		ImageIcon icon6 = new ImageIcon(getClass().getResource("/img/imgresidencia2.png"));
		Image img6 = icon6.getImage().getScaledInstance(129, 128, Image.SCALE_SMOOTH);
		lblNewLabel_5.setIcon(new ImageIcon(img6));
		lblNewLabel_5.setBounds(44, 10, 128, 128);
		panel_5.add(lblNewLabel_5);
		
		JLabel lblprecioextra_2 = new JLabel("+100*");
		lblprecioextra_2.setForeground(new Color(255, 94, 94));
		lblprecioextra_2.setBounds(86, 200, 46, 14);
		panel_5.add(lblprecioextra_2);
		// TTTTTTTTT
		
		
		

	}
	}


