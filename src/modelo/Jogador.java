package modelo;

public class Jogador {
    private int matricula;
    private String nome;
    private int qtdVitorias;

    // Construtor
    public Jogador(int matricula, String nome, int qtdVitorias) {
        this.matricula = matricula;
        this.nome = nome;
        this.qtdVitorias = qtdVitorias;
    }

    // Getters e Setters
    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQtdVitorias() {
        return qtdVitorias;
    }

    public void setQtdVitorias(int qtdVitorias) {
        this.qtdVitorias = qtdVitorias;
    }
}
