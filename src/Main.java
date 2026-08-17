public class Main {

    public static void main(String[] args) {

        // Criamos um objeto Livro com suas informações específicas.
        Livro livro = new Livro(
                1,
                "O Senhor dos Anéis",
                "J. R. R. Tolkien",
                "Fantasia"
        );

        // Exibe as informações do livro utilizando os métodos herdados
        // e os métodos específicos da classe Livro.
        System.out.println("Código: " + livro.getCodigo());
        System.out.println("Título: " + livro.getTitulo());
        System.out.println("Autor: " + livro.getAutor());
        System.out.println("Gênero: " + livro.getGenero());

        // Exibe as regras específicas de empréstimo do livro.
        System.out.println("Prazo de empréstimo: "
                + livro.getPrazoDias() + " dias");

        System.out.println("Multa por dia: R$ "
                + livro.getMultaPorDia());
    }
}