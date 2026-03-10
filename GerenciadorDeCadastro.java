public interface GerenciadorDeCadastro {

    void cadastraAluno(Aluno aluno) throws AlunoJaExisteException;

    Aluno pesquisaAluno(String matricula) throws AlunoNaoEncontradoException;

    void removeAluno(String matricula) throws AlunoNaoEncontradoException;
}