// Classe usada para testar o sistema da biblioteca.
public class Main {

    public static void main(String[] args) {

        // Cria uma nova biblioteca.
        Biblioteca biblioteca = new Biblioteca();

        // Cria os livros.
        Livro livro1 = new Livro(
                1,
                "Java para Iniciantes",
                "Herbert Schildt",
                "Programação"
        );

        Livro livro2 = new Livro(
                2,
                "POO com Java",
                "Deitel",
                "Programação"
        );

        Livro livro3 = new Livro(
                3,
                "Banco de Dados",
                "Autor Desconhecido",
                "Tecnologia"
        );

        Livro livro4 = new Livro(
                4,
                "Spring Boot",
                "Autor Desconhecido",
                "Programação"
        );

        // Cadastra os livros na biblioteca.
        biblioteca.cadastrarItem(livro1);
        biblioteca.cadastrarItem(livro2);
        biblioteca.cadastrarItem(livro3);
        biblioteca.cadastrarItem(livro4);

        // Cria um aluno.
        Aluno aluno = new Aluno("Gilmar");

        // Cadastra o aluno.
        biblioteca.cadastrarUsuario(aluno);

        // Realiza três empréstimos com sucesso.
        biblioteca.emprestar(1, "Gilmar");
        biblioteca.emprestar(2, "Gilmar");
        biblioteca.emprestar(3, "Gilmar");

        // O quarto empréstimo deve ser recusado.
        biblioteca.emprestar(4, "Gilmar");

        // Mostra o acervo depois dos empréstimos.
        System.out.println("\n--- ACERVO ---");
        biblioteca.listarAcervo();

        // Devolve um livro.
        System.out.println("\n--- DEVOLUÇÃO ---");
        biblioteca.devolver(1, "Gilmar");

        // Mostra o acervo novamente.
        System.out.println("\n--- ACERVO APÓS DEVOLUÇÃO ---");
        biblioteca.listarAcervo();
    }
}