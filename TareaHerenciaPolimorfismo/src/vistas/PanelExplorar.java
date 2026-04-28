package vistas;

import javax.swing.*;
import java.awt.*;
import main.MainFrame;

public class PanelExplorar extends JPanel {
	private MainFrame frame;
	public PanelExplorar(MainFrame frame) {
		this.frame = frame;
		
		setLayout(new BorderLayout()); //esto se puede cambiar
	}

}
