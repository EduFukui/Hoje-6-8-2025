package Model;

public class Aluno {
    private int id;
    private String nome;
    private int idade;
    private String telefone;

    // Construtor completo
    public Aluno(int id,String nome, int idade, String telefone) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.telefone = telefone;
    }

    // Construtor sem ID
    public Aluno(String nome, int idade, String telefone) {
        this.nome = nome;
        this.idade = idade;
        this.telefone = telefone;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getTelefone() {
        return telefone;
    }

    @Override
    public String toString() {
        return "Dinossauro [ID=" + id + ", Nome=" + nome + ", Idade=" + idade +
                ", Telefone=" +telefone+ "]";
    }
}
