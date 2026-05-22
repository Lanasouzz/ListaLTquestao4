import java.util.ArrayList;

class LivroNaoEncontradoException extends Exception {
    public LivroNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}

class EmprestimoInvalidoException extends Exception {
    public EmprestimoInvalidoException(String mensagem) {
        super(mensagem);
    }
}

class LimiteAcervoException extends Exception {
    public LimiteAcervoException(String mensagem) {
        super(mensagem);
    }
}

class Livro {

    int id;
    String titulo;
    String autor;
    boolean foiEmprestado;

    public Livro(int id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.foiEmprestado = false;
    }
}

class Biblioteca {

    ArrayList<Livro> livros = new ArrayList<>();
    final int LIMITE = 100;

    public void adicionarLivro(Livro livro) throws LimiteAcervoException {

        if (livros.size() >= LIMITE) {
            throw new LimiteAcervoException(
                    "O limite foi atingido.");
        }

        livros.add(livro);

        System.out.println("Livro foi adicionado: " + livro.titulo);
    }

    public Livro buscarLivro(int id)
            throws LivroNaoEncontradoException {

        for (Livro livro : livros) {

            if (livro.id == id) {
                return livro;
            }
        }

        throw new LivroNaoEncontradoException(
                "Não achamos o livro que voce procura");
    }

    public void emprestarLivro(int id)
            throws LivroNaoEncontradoException,
            EmprestimoInvalidoException {

        Livro livro = buscarLivro(id);

        if (livro.foiEmprestado) {
            throw new EmprestimoInvalidoException(
                    "O livro que você quer já está emprestado.");
        }

        livro.foiEmprestado = true;

        System.out.println("O livro foi emprestado");
    }

    public void devolverLivro(int id)
            throws LivroNaoEncontradoException {

        Livro livro = buscarLivro(id);

        livro.foiEmprestado = false;

        System.out.println("O livro foi devolvido");
    }
}

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        try {

            biblioteca.adicionarLivro(
                    new Livro(1, "O pequeno principe", "Antoine de Saint-Exupéry\n"));

            biblioteca.adicionarLivro(
                    new Livro(2, "O cortiço", "Aluísio Azevedo\n"));

        } catch (LimiteAcervoException e) {

            System.out.println(e.getMessage());
        }

        try {

            biblioteca.emprestarLivro(2);

        } catch (LivroNaoEncontradoException |
                 EmprestimoInvalidoException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println("Seu atendimento chegou ao fim");
        }

        try {

            biblioteca.emprestarLivro(2);

        } catch (LivroNaoEncontradoException |
                 EmprestimoInvalidoException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println("Sua sessão de atendimento foi finalizada com sucesso.");
        }

        try {

            biblioteca.buscarLivro(99);

        } catch (LivroNaoEncontradoException e) {

            System.out.println(e.getMessage());
        }
    }
}