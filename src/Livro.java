public class Livro extends ItemBiblioteca {

    // Representa o autor do livro.
    private String autor;

    // Representa o gênero ou categoria do livro.
    private String genero;

    // O construtor recebe as informações do livro e envia
    // os dados gerais para a classe ItemBiblioteca.
    public Livro(int codigo, String titulo, String autor, String genero) {
        super(codigo, titulo);
        this.autor = autor;
        this.genero = genero;
    }

    // Retorna o autor do livro.
    public String getAutor() {
        return autor;
    }

    // Retorna o gênero do livro.
    public String getGenero() {
        return genero;
    }

    // Define o prazo de empréstimo específico para livros.
    @Override
    public int getPrazoDias() {
        return 14;
    }

    // Define o valor da multa por dia de atraso para livros.
    @Override
    public double getMultaPorDia() {
        return 0.50;
    }
}