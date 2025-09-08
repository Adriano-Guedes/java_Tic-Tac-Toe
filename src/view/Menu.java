package view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListCellRenderer;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;

import dominio.DBConnection;
import modelo.Jogador;

public class Menu extends JFrame{

    int matriculaJogador = 0;
    String nomeJogador = "";

    public Menu(JPanel cP) {
		iniciarMenu(cP);
	}

    public void iniciarMenu(JPanel contentPane) {
        contentPane.removeAll();
        contentPane.setLayout(null);
        
        List<Jogador> jogadores = new ArrayList<>();
        try {
        	jogadores = DBConnection.consultarHistoricoCompleto();
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
        int qtdVitoriasIA = 0;
        try {
        	qtdVitoriasIA = DBConnection.consultarVitoriasIA();
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

        // Agora adiciona os outros componentes por cima
        JLabel lab1 = new JLabel("JOGO DA IDOSA");
        lab1.setFont(new Font("Comic Sans MS", Font.BOLD, 32));
        lab1.setBounds(90, 40, 300, 100);
        contentPane.add(lab1);

        JLabel labMatricula = new JLabel("Jogador:");
        labMatricula.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        labMatricula.setBounds(100, 127, 250, 25);
        contentPane.add(labMatricula);

        JComboBox<Jogador> comboBox = new JComboBox<>(jogadores.toArray(new Jogador[0]));
        comboBox.setBounds(100, 150, 250, 25);
        comboBox.setRenderer(new ListCellRenderer<Jogador>() {
            @Override
            public Component getListCellRendererComponent(JList<? extends Jogador> list, Jogador jogador, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = new JLabel();
                if (jogador != null) {
                    label.setText(jogador.getNome() + " - " + jogador.getMatricula());
                }
                return label;
            }
        });
        contentPane.add(comboBox);
        if (!jogadores.isEmpty()) {
            // Exibir o valor da matrícula do jogador selecionado
            comboBox.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Jogador jogadorSelecionado = (Jogador) comboBox.getSelectedItem();
                    if (jogadorSelecionado != null) {
                        matriculaJogador = jogadorSelecionado.getMatricula();
                        nomeJogador = jogadorSelecionado.getNome();
                        //System.out.println("Matrícula do jogador selecionado: " + matriculaJogador);
                    }
                }
            });
        } else {
            System.out.println(jogadores);
        }
        
        JButton iniciarJogo = new JButton("PLAY");
        iniciarJogo.setBounds(150, 190, 150, 35);
        iniciarJogo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Mapa(contentPane, matriculaJogador, nomeJogador);
            }
        });
        contentPane.add(iniciarJogo);

        JButton cadastrarJogador = new JButton("Cadastrar Jogador");
        cadastrarJogador.setBounds(150, 240, 150, 25);
        cadastrarJogador.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Cadastro(contentPane);
            }
        });
        contentPane.add(cadastrarJogador);
        
        JLabel placarIA = new JLabel("PLACAR I.A: " + qtdVitoriasIA);
        placarIA.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        placarIA.setBounds(150, 270, 150, 25);
        placarIA.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(placarIA);

        // Dados da tabela
        String[][] dados = new String[jogadores.size()][3];
        for (int i = 0; i < jogadores.size(); i++) {
            Jogador jogador = jogadores.get(i);
            dados[i][0] = Integer.toString(jogador.getMatricula());// Matricula
            dados[i][1] = jogador.getNome();// Nome
            dados[i][2] = String.valueOf(jogador.getQtdVitorias());// Vitórias
        }

        // Nomes das colunas
        String[] colunas = { "Mat", "Nome", "Nº Vitórias" };

        // Centralizar os dados na coluna 1
        DefaultTableCellRenderer centralizar = new DefaultTableCellRenderer();
        centralizar.setHorizontalAlignment(SwingConstants.CENTER);

        JTable tabela = new JTable(dados, colunas);
        tabela.setPreferredScrollableViewportSize(new Dimension(350, 100));
        tabela.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(150);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(50);
        tabela.getColumnModel().getColumn(2).setCellRenderer(centralizar);

        // Adicionando o JTable a um JScrollPane
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBounds(85, 300, 300, 166); // Posiciona o JScrollPane manualmente
        contentPane.add(scrollPane);
        
        // Adiciona a imagem de fundo primeiro
        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon(Menu.class.getResource("/imagens/jogo-ganho-background.png")));
        lblNewLabel.setBounds(0, 0, 1280, 561);
        contentPane.add(lblNewLabel);


        contentPane.revalidate();
        contentPane.repaint();
    }


}
