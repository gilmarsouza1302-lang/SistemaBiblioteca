// Classe responsável por controlar itens e usuários da biblioteca.
public class Biblioteca {

    // Arrays de tamanho fixo para armazenar os dados.
    private ItemBiblioteca[] itens;
    private Usuario[] usuarios;

    // Define o tamanho dos arrays.
    public Biblioteca() {
        itens = new ItemBiblioteca[10];
        usuarios = new Usuario[10];
    }

    // Cadastra o item na primeira posição disponível.
    public void cadastrarItem(ItemBiblioteca item) {

        for (int i = 0; i < itens.length; i++) {

            // Procura uma posição vazia.
            if (itens[i] == null) {
                itens[i] = item;
                return;
            }
        }

        System.out.println("Acervo cheio, não foi possível cadastrar: " + item.getTitulo());
    }

    // Cadastra o usuário na primeira posição disponível.
    public void cadastrarUsuario(Usuario usuario) {

        for (int i = 0; i < usuarios.length; i++) {

            // Procura uma posição vazia.
            if (usuarios[i] == null) {
                usuarios[i] = usuario;
                return;
            }
        }

        System.out.println("Limite de usuários cadastrados atingido: " + usuario.getNome());
    }

    // Realiza o empréstimo respeitando as regras da biblioteca.
    public void emprestar(int codigo, String nomeUsuario) {

        // Procura o item e o usuário.
        ItemBiblioteca item = buscarItem(codigo);
        Usuario usuario = buscarUsuario(nomeUsuario);

        // Verifica se os dados foram encontrados.
        if (item == null || usuario == null) {
            System.out.println("Item ou usuário não encontrado.");
            return;
        }

        // Verifica se o item está disponível.
        if (!item.isDisponivel()) {
            System.out.println("Item indisponível.");
            return;
        }

        // Verifica o limite de empréstimos do usuário.
        if (usuario.getQuantidadeEmprestada() >= usuario.getLimiteItens()) {
            System.out.println("Limite de empréstimos atingido.");
            return;
        }

        // Atualiza o item e a quantidade de empréstimos.
        item.emprestar();
        usuario.adicionarEmprestimo();

        System.out.println("Empréstimo realizado com sucesso.");
    }

    // Realiza a devolução do item.
    public void devolver(int codigo, String nomeUsuario) {

        // Procura o item e o usuário.
        ItemBiblioteca item = buscarItem(codigo);
        Usuario usuario = buscarUsuario(nomeUsuario);

        // Verifica se os dados foram encontrados.
        if (item == null || usuario == null) {
            System.out.println("Item ou usuário não encontrado.");
            return;
        }

        // Marca o item como disponível novamente.
        item.devolver();

        // Diminui a quantidade de empréstimos.
        usuario.removerEmprestimo();

        System.out.println("Item devolvido com sucesso.");
    }

    // Lista todos os itens cadastrados.
    public void listarAcervo() {

        // Percorre os itens sem verificar o tipo.
        for (ItemBiblioteca item : itens) {

            if (item != null) {
                System.out.println(
                        item.getCodigo() + " - " +
                                item.getTitulo() + " - Disponível: " +
                                item.isDisponivel()
                );
            }
        }
    }

    // Procura um item pelo código.
    private ItemBiblioteca buscarItem(int codigo) {

        for (ItemBiblioteca item : itens) {

            if (item != null && item.getCodigo() == codigo) {
                return item;
            }
        }

        // Retorna null se o item não existir.
        return null;
    }

    // Procura um usuário pelo nome.
    private Usuario buscarUsuario(String nome) {

        for (Usuario usuario : usuarios) {

            if (usuario != null && usuario.getNome().equals(nome)) {
                return usuario;
            }
        }

        // Retorna null se o usuário não existir.
        return null;
    }
}