package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import dal.Botao;
import dal.RetornoResultado;

public class Mapa extends JFrame {

	public int valorBotao = 1;
	private boolean vezJogador = true;
	Random random = new Random();
	
	public Mapa(JPanel contentPane, int jogadorMat, String nomeJogador) {
		valorBotao = 1;
		inicioJogo(contentPane, jogadorMat, nomeJogador);
	}
	
	public void inicioJogo(JPanel contentPane, int jogadorMat, String nomeJogador) {	
		contentPane.removeAll();
		contentPane.setLayout(null);
		
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		Botao btn1 = new Botao(1,115, 80, 70, 70,contentPane);
		Botao btn2 = new Botao(2,200, 80, 70, 70,contentPane);
		Botao btn3 = new Botao(3,285, 80, 70, 70,contentPane);
		Botao btn4 = new Botao(4,115, 160, 70, 70,contentPane);
		Botao btn5 = new Botao(5,200, 160, 70, 70,contentPane);
		Botao btn6 = new Botao(6,285, 160, 70, 70,contentPane);
		Botao btn7 = new Botao(7,115, 240, 70, 70,contentPane);
		Botao btn8 = new Botao(8,200, 240, 70, 70,contentPane);
		Botao btn9 = new Botao(9,285, 240, 70, 70,contentPane);


		List<Botao> listaDeBotoes = new ArrayList<>();
	     listaDeBotoes.add(btn1);
	     listaDeBotoes.add(btn2);
	     listaDeBotoes.add(btn3);
	     listaDeBotoes.add(btn4);
	     listaDeBotoes.add(btn5);
	     listaDeBotoes.add(btn6);
	     listaDeBotoes.add(btn7);
	     listaDeBotoes.add(btn8);
	     listaDeBotoes.add(btn9);
	     
	     
	     
	     for (int i = 0; i < listaDeBotoes.size(); i++) {
	    	    final JTextField entry = new JTextField(Integer.toString(i), 20);

	    	    if (vezJogador) {
	    	        // Adiciona o listener apenas se for a vez do jogador
	    	        listaDeBotoes.get(i).btn.addActionListener(new ActionListener() {
	    	            public void actionPerformed(ActionEvent e) {
	    	                int index = Integer.parseInt(entry.getText());
	    	                if (vezJogador) {
	    	                    RetornoResultado retorno = listaDeBotoes.get(index).SetValorJogador(listaDeBotoes);
	    	                    if (retorno.preencheu) {
	    	                        vezJogador = false; // Troca a vez para a IA
	    	                    }

	    	                    if (retorno.vencedor != -1) {
	    	                        btn1.CleanTable(listaDeBotoes);
	    	                        new JogoGanho(contentPane, retorno.vencedor, jogadorMat, nomeJogador);
	    	                    } else {
	    	                        // Se não houver vencedor, a IA joga automaticamente
	    	                        jogarIA(listaDeBotoes, btn1, contentPane, jogadorMat, nomeJogador);
	    	                    }
	    	                }
	    	            }
	    	        });
	    	    }
	    	}
		
	  // Botão "Reiniciar"
//	    JButton btnResetTable = new JButton("REINICIAR");
//		btnResetTable.addActionListener(new ActionListener() {
//            public void actionPerformed(ActionEvent e) {
//            	btn1.CleanTable(listaDeBotoes);
//            }
//        });
//		btnResetTable.setBounds(175, 400, 100, 25);
//		contentPane.add(btnResetTable);
		
        JButton iniciarJogo = new JButton("REINICIAR");
        iniciarJogo.setBounds(175, 400, 100, 25);
        iniciarJogo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Mapa(contentPane, jogadorMat, nomeJogador);
            }
        });
        contentPane.add(iniciarJogo);

		
        // Botão "Cancelar"
        JButton cancelarCadastro = new JButton("MENU");
        cancelarCadastro.setBounds(175, 430, 100, 25);
        cancelarCadastro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Menu(contentPane);
            }
        });
        contentPane.add(cancelarCadastro);

	     
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(Mapa.class.getResource("/imagens/tabuleiro-jogo-da-velha.png")));
		lblNewLabel.setBounds(0, 0, 1280, 561);
		contentPane.add(lblNewLabel);		
		
        contentPane.revalidate();
        contentPane.repaint();
	}
	
	public void resetar(List<JButton> lista) {
		lista.forEach(a -> {
			a.setIcon(new ImageIcon(Mapa.class.getResource("")));
		});
	}
	
	private void jogarIA(List<Botao> listaDeBotoes, Botao btn1, JPanel contentPane, int jogadorMat, String nomeJogador) {
	    if (!vezJogador) { // Só joga se não for a vez do jogador
	        int[][] combinacoesVitoria = {
	            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
	            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
	            {0, 4, 8}, {2, 4, 6}
	        };

	        RetornoResultado retorno = null;
	        boolean jogadaFeita = false;

	        // Tenta encontrar uma jogada vencedora
	        for (int[] combinacao : combinacoesVitoria) {
	            int posicaoVazia = -1;
	            int contadorIA = 0;

	            for (int posicao : combinacao) {
	                if (listaDeBotoes.get(posicao).valor == 0) { // Valor da IA
	                    contadorIA++;
	                } else if (listaDeBotoes.get(posicao).valor == -1) { // Botão disponível
	                    posicaoVazia = posicao;
	                }
	            }

	            // Se houver duas marcas da IA e uma posição disponível, faz a jogada
	            if (contadorIA == 2 && posicaoVazia != -1) {
	                retorno = listaDeBotoes.get(posicaoVazia).SetValorIA(listaDeBotoes);
	                jogadaFeita = true;
	                break;
	            }
	        }

	        // Se não encontrou uma jogada vencedora, tenta bloquear o jogador
	        if (!jogadaFeita) {
	            for (int[] combinacao : combinacoesVitoria) {
	                int posicaoVazia = -1;
	                int contadorJogador = 0;

	                for (int posicao : combinacao) {
	                    if (listaDeBotoes.get(posicao).valor == 1) { // Valor do jogador
	                        contadorJogador++;
	                    } else if (listaDeBotoes.get(posicao).valor == -1) { // Botão disponível
	                        posicaoVazia = posicao;
	                    }
	                }

	                // Se houver duas marcas do jogador e uma posição disponível, bloqueia a jogada
	                if (contadorJogador == 2 && posicaoVazia != -1) {
	                    retorno = listaDeBotoes.get(posicaoVazia).SetValorIA(listaDeBotoes);
	                    jogadaFeita = true;
	                    break;
	                }
	            }
	        }

	     // Se não encontrou uma jogada para vencer ou bloquear, joga em um campo aleatório disponível
	        if (!jogadaFeita) {
	            List<Integer> posicoesVazias = new ArrayList<>();
	            
	            // Coleta todas as posições vazias
	            for (int i = 0; i < listaDeBotoes.size(); i++) {
	                if (listaDeBotoes.get(i).valor == -1) { // Botão disponível
	                    posicoesVazias.add(i);
	                }
	            }
	            
	            // Se houver posições vazias, escolhe uma aleatoriamente
	            if (!posicoesVazias.isEmpty()) {
	                Random random = new Random();
	                int indiceAleatorio = random.nextInt(posicoesVazias.size());
	                int posicaoEscolhida = posicoesVazias.get(indiceAleatorio);
	                retorno = listaDeBotoes.get(posicaoEscolhida).SetValorIA(listaDeBotoes);
	            }
	        }


	        vezJogador = true; // Troca a vez de volta para o jogador

	        // Verifica se há um vencedor após a jogada da IA
	        if (retorno != null && retorno.vencedor != -1) {
	            btn1.CleanTable(listaDeBotoes);
	            new JogoGanho(contentPane, retorno.vencedor, jogadorMat, nomeJogador);
	        }
	    }
	}



}