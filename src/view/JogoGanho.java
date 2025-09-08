package view;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import dominio.DBConnection;

public class JogoGanho extends JFrame{
	
	public JogoGanho(JPanel contentPane, int resultado,int jogadorMat, String nomeJogador) {
		iniciarTelaJogoGanho(contentPane, resultado, jogadorMat, nomeJogador);
	}
	
	public void iniciarTelaJogoGanho(JPanel contentPane, int resultado, int jogadorMat, String nomeJogador){
		contentPane.removeAll();
		contentPane.setLayout(null);
		
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		String vencedor = "";
		contentPane.setLayout(null);
		
		if(resultado == 0) {
			vencedor = "I.A";
			try {
    			DBConnection.salvarVitoriaIA();
    		} catch (SQLException ex) {
    			ex.printStackTrace();
    		}
		}else if(resultado == 1) {
			vencedor = nomeJogador;
			if (jogadorMat > 0) {
        		try {
        			DBConnection.salvarVitoriaJogador(jogadorMat);
        		} catch (SQLException ex) {
        			ex.printStackTrace();
        		}
			}
		}else {
			vencedor = "IDOSA";
		}
		
		JLabel textVitoria = new JLabel("VITÓRIA DO(A):");
		contentPane.add(textVitoria);
		textVitoria.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
		textVitoria.setVisible(true); 
		textVitoria.setBounds(130, 100, 300, 100);
		
		System.out.println(resultado);
		JLabel textVencedor = new JLabel(vencedor);
		contentPane.add(textVencedor);
		textVencedor.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
		textVencedor.setHorizontalAlignment(SwingConstants.CENTER);
		textVencedor.setVisible(true); 
		textVencedor.setBounds(80, 130, 300, 100);
		
		// Botão "Jogar de novo"
		JButton iniciarJogo = new JButton("JOGAR DE NOVO");
        iniciarJogo.setBounds(150, 300, 150, 35);
        iniciarJogo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Mapa(contentPane, jogadorMat, nomeJogador);
            }
        });
        contentPane.add(iniciarJogo);
        
        // Botão "Cancelar"
        JButton cancelarCadastro = new JButton("MENU");
        cancelarCadastro.setBounds(175, 350, 100, 25);
        cancelarCadastro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Menu(contentPane);
            }
        });
        contentPane.add(cancelarCadastro);
        		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(Mapa.class.getResource("/imagens/jogo-ganho-background.png")));
		lblNewLabel.setBounds(0, 0, 1280, 561);
		contentPane.add(lblNewLabel);
		
		contentPane.revalidate();
        contentPane.repaint();
	}
}
