package view;

import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Janela {
	
	public JFrame frame;
	public JPanel p = new JPanel();
	
	Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    double screenWidth = screenSize.getWidth();
    double screenHeight = screenSize.getHeight();
    int centerWindowX = (int) ((screenWidth - 435) / 2);
    int centerWindowY = (int) ((screenHeight - 572) / 2);

    public Janela() {
        // Criação do JFrame
        frame = new JFrame();
        frame.setSize(435, 572);
        frame.setResizable(false);
        frame.setBounds(centerWindowX, centerWindowY, 435, 572);
        frame.setTitle("Jogo da E-DOSA");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Adicionando o JPanel ao JFrame
        frame.add(p);

        // Tornando a janela visível
        frame.setVisible(true);
    }
}
