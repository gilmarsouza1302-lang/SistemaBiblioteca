public abstract class ItemBiblioteca {
// "ItemBiblioteca é uma classe abstrata porque representa
// um item genérico da biblioteca. Os tipos específicos,
// como Livro e Revista, vão herdar dela."


    // Dados básicos do item
    private int codigo;
    private String titulo;
    private boolean disponivel;
    // por que os atributos são private:
    //"Para aplicar encapsulamento. O acesso aos dados é
    // feito através dos métodos da classe."


    // Todo item começa disponível
    public ItemBiblioteca(int codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponivel = true;
    }

    // Retorna o código do item
    public int getCodigo() {
        return codigo;
    }

    // Retorna o título do item
    public String getTitulo() {
        return titulo;
    }

    // Verifica se o item está disponível
    public boolean isDisponivel() {
        return disponivel;
    }

    // Marca o item como emprestado
    public void emprestar() {
        disponivel = false;
    }

    // Marca o item como disponível novamente
    public void devolver() {
        disponivel = true;
    }
    // Cada tipo de item define seu próprio prazo
    public abstract int getPrazoDias();

    // Cada tipo de item define sua própria multa
    public abstract double getMultaPorDia();
}