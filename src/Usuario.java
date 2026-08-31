// Classe abstrata que representa um usuário da biblioteca.
public abstract class Usuario {

    // Dados básicos do usuário.
    private String nome;
    private int quantidadeEmprestada;

    // Todo usuário começa sem empréstimos.
    public Usuario(String nome) {
        this.nome = nome;
        this.quantidadeEmprestada = 0;
    }

    // Retorna o nome do usuário.
    public String getNome() {
        return nome;
    }

    // Retorna a quantidade de itens emprestados.
    public int getQuantidadeEmprestada() {
        return quantidadeEmprestada;
    }

    // Aumenta a quantidade de empréstimos.
    public void adicionarEmprestimo() {
        quantidadeEmprestada++;
    }

    // Diminui a quantidade de empréstimos, sem deixar ficar negativa.
    public void removerEmprestimo() {
        if (quantidadeEmprestada > 0) {
            quantidadeEmprestada--;
        }
    }

    // Cada tipo de usuário define seu próprio limite.
    public abstract int getLimiteItens();
}