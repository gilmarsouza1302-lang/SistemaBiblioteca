// Professor herda as características de Usuario.
public class Professor extends Usuario {

    // Construtor do professor.
    public Professor(String nome) {
        super(nome);
    }

    // Define o limite de empréstimos do professor.
    @Override
    public int getLimiteItens() {
        return 5;
    }
}