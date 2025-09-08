package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.SQLException;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import dominio.DBConnection;

public class Cadastro extends JFrame{
	
    public Cadastro(JPanel contentPane) {
    	atualiarCadastro(contentPane);
    }

	public void atualiarCadastro(JPanel contentPane) {
		contentPane.removeAll();
        contentPane.setLayout(null);
        
        // Adicionando o título
        JLabel lab1 = new JLabel("CADASTRO DE JOGADOR");
        lab1.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        lab1.setBounds(95, 50, 300, 100);
        contentPane.add(lab1);
        
        // Adicionando mensagem de erro
        JLabel labCadastradoSucesso = new JLabel("CADASTRADO COM SUCESSO");
        labCadastradoSucesso.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        labCadastradoSucesso.setBounds(125, 140, 250, 25);
        labCadastradoSucesso.setForeground(new Color(0, 128, 0));
        labCadastradoSucesso.setVisible(false);
        contentPane.add(labCadastradoSucesso); 
        
        // Adicionando mensagem de erro
        JLabel labErroSQL = new JLabel("ERRO AO CADASTRAR");
        labErroSQL.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        labErroSQL.setBounds(145, 140, 250, 25);
        labErroSQL.setForeground(Color.RED);
        labErroSQL.setVisible(false);
        contentPane.add(labErroSQL); 

        // Adicionando mensagem de erro
        JLabel labErroCampos = new JLabel("PREENCHA OS CAMPOS");
        labErroCampos.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        labErroCampos.setBounds(145, 140, 250, 25);
        labErroCampos.setForeground(Color.RED);
        labErroCampos.setVisible(false);
        contentPane.add(labErroCampos); 
        
        // Adicionando o campo "Matrícula"
        JLabel labMatricula = new JLabel("Matrícula:");
        labMatricula.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        labMatricula.setBounds(100, 180, 250, 25);
        contentPane.add(labMatricula);

        JTextField textFieldMatricula = new JTextField();
        textFieldMatricula.setBounds(100, 200, 250, 25);
        contentPane.add(textFieldMatricula);
        
        textFieldMatricula.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                // Permite apenas números
                if (!Character.isDigit(c)) {
                    e.consume();  // Ignora a tecla pressionada
                }
            }
        });

        // Adicionando o campo "Nome"
        JLabel labNome = new JLabel("Nome:");
        labNome.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        labNome.setBounds(100, 230, 250, 25);
        contentPane.add(labNome);

        JTextField textFieldNome = new JTextField();
        textFieldNome.setBounds(100, 250, 250, 25);
        contentPane.add(textFieldNome);

        // Botão "Cadastrar"
        JButton salvarJogador = new JButton("Cadastrar");
        salvarJogador.setBounds(175, 300, 100, 25);
        salvarJogador.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = textFieldNome.getText();
                int matricula = Integer.parseInt(textFieldMatricula.getText());
                //System.out.println(nome + " - " + matricula);
            	if (nome != null && !nome.trim().isEmpty() || matricula <= 0) {
            		try {
            			DBConnection.cadastrarJogador(matricula, nome);
            			labErroCampos.setVisible(false);
            			labErroSQL.setVisible(false);
            			labCadastradoSucesso.setVisible(true);
            			//new Menu(contentPane);
            		} catch (SQLException ex) {
            			//System.out.println("erro");
            			labCadastradoSucesso.setVisible(false);
            			labErroCampos.setVisible(false);
            			labErroSQL.setVisible(true);
            			ex.printStackTrace();
            		} catch (NumberFormatException  ex) {
            			//System.out.println("erro");
            			labCadastradoSucesso.setVisible(false);
            			labErroSQL.setVisible(false);
            			labErroCampos.setVisible(true);
            			ex.printStackTrace();
            		}            		
            	}else {
            		labCadastradoSucesso.setVisible(false);
        			labErroSQL.setVisible(false);
        			labErroCampos.setVisible(true);
            	}
            	contentPane.revalidate();
                contentPane.repaint();
            }
        });
        contentPane.add(salvarJogador);

        // Botão "Cancelar"
        JButton cancelarCadastro = new JButton("Voltar");
        cancelarCadastro.setBounds(175, 330, 100, 25);
        cancelarCadastro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Menu(contentPane);
            }
        });
        contentPane.add(cancelarCadastro);

        // Adicionando o fundo
        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon(Menu.class.getResource("/imagens/jogo-ganho-background.png")));
        lblNewLabel.setBounds(0, 0, 1280, 561);
        contentPane.add(lblNewLabel);

        // Atualizando o painel
        contentPane.revalidate();
        contentPane.repaint();
	}

}
