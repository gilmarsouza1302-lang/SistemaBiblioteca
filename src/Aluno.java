// Aluno herda as características de Usuario.
public class Aluno extends Usuario {

    // Construtor do aluno.
    public Aluno(String nome) {
        super(nome);
    }

    // Define o limite de empréstimos do aluno.
    @Override
    public int getLimiteItens() {
        return 3;
    }
}