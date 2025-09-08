package controle;

import view.Janela;
import view.Menu;

public class Programa{
	
	public static void main(String[] args) {
		Janela janela = new Janela();
    	new Menu(janela.p);
	}
}
