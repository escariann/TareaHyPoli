package vistas;

import javax.swing.*;
import java.awt.*;
import main.MainFrame;

public class PanelDetalles extends JPanel{
	private MainFrame frame;
	public PanelDetalles(MainFrame frame) {
		this.frame = frame;
		
		setLayout(new BorderLayout()); //esto se puede cambiar
		
	}

}
