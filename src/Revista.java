// Revista herda as características de ItemBiblioteca.
public class Revista extends ItemBiblioteca {

    // Construtor da Revista.
    public Revista(int codigo, String titulo) {
        super(codigo, titulo);
    }

    // Define o prazo de empréstimo da revista.
    @Override
    public int getPrazoDias() {
        return 7;
    }

    // Define a multa diária da revista.
    @Override
    public double getMultaPorDia() {
        return 1.00;
    }
}