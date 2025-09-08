package dal;

import java.awt.Color;
import java.awt.Image;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import view.Mapa;

public class Botao {
	
	
	Color corHexadecimalBotao = Color.decode("#e3dde4");
	public int index;
	public int valor = -1;
	public JButton btn = new JButton();
	
	public Botao(int index, int x,int y,int w,int h, JPanel painel){
	this.index = index;
	btn.setBounds(x, y, w, h);
	painel.add(btn);
	btn.setBorder(BorderFactory.createEmptyBorder());
    btn.setContentAreaFilled(false);
    btn.setBorderPainted(false);
    btn.setFocusPainted(false);
	}
	
	ImageIcon iconO = new ImageIcon(Mapa.class.getResource("/imagens/O.png"));
	ImageIcon iconX = new ImageIcon(Mapa.class.getResource("/imagens/X.png"));
	
	Image resizedO = iconO.getImage().getScaledInstance(50, 50, java.awt.Image.SCALE_SMOOTH);
	Image resizedX = iconX.getImage().getScaledInstance(50, 50, java.awt.Image.SCALE_SMOOTH);
		
	public RetornoResultado SetValorJogador(List <Botao> listaBtns) {
		RetornoResultado retorno = new RetornoResultado(-1, false);
		this.btn.setIcon(new ImageIcon(resizedX));
		retorno.preencheu = true;
		this.valor = 1;
		int respVitoria = VerificarVitoria(listaBtns);
		retorno.vencedor = respVitoria;
		return retorno;
	}
	
	public RetornoResultado SetValorIA(List <Botao> listaBtns) {
		RetornoResultado retorno = new RetornoResultado(-1, false);
		if(this.valor != -1) return retorno;
		this.btn.setIcon(new ImageIcon(resizedO));
		retorno.preencheu = true;
		this.valor = 0;
		int respVitoria = VerificarVitoria(listaBtns);
		retorno.vencedor = respVitoria;
		return retorno;
	}
	
	public void CleanTable(List <Botao> lista ) {
		lista.forEach(a -> {
			a.btn.setIcon(new ImageIcon(Mapa.class.getResource("")));
			a.valor = -1;
		});
	}
	
	public int VerificarVitoria(List <Botao> lista) {
	
		int[] valores = new int[9];
		for(int i = 0; i < lista.size(); i++) {
		    valores[i] = lista.get(i).valor;
		}
		
		//COMBINAÇÕES DE VITÓRIA POR INDEX = 1,2,3 - 4,5,6 - 7,8,9 - 1,4,7 - 1,5,9 - 2,5,8 - 3,6,9 - 3,5,7
		
		if(allEqual(0, 1, 2, valores)) {
			return valores[0];
		} else if(allEqual(3, 4, 5, valores)) {
			return valores[3];
		} else if(allEqual(6, 7, 8, valores)) {
			return valores[6];
		} else if(allEqual(0, 3, 6, valores)) {
			return valores[0];
		} else if(allEqual(0, 4, 8, valores)) {
			return valores[0];
		} else if(allEqual(1, 4, 7, valores)) {
			return valores[1];
		} else if(allEqual(2, 5, 8, valores)) {
			return valores[2];
		} else if(allEqual(2, 4, 6, valores)) {
			return valores[2];
		} else if(verificarValoresDiferentesDeZero(valores)) {
			return 2;
		} else {
			return -1;
		}
	}
	
	private static boolean allEqual(int a, int b, int c, int[] valores) {
		if(valores[a] == -1 || valores[b] == -1 || valores[c] == -1) return false;
        return valores[a] == valores[b] && valores[b] == valores[c];
    }
	public static boolean verificarValoresDiferentesDeZero(int[] array) {
        for (int valor : array) {
            if (valor == -1) {
                return false;
            }
        }
        return true;
    }
}
