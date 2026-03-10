import java.io.IOException;
import java.util.HashMap;

public class SistemaAlunos {

    private HashMap<String, Aluno> alunos;
    private GravadorDeDados gravador;

    // construtor padrão → sistema real
    public SistemaAlunos() {

        gravador = new GravadorDeDados("alunos.dat");
        alunos = gravador.recuperarAlunos();

    }

    // construtor usado nos testes
    public SistemaAlunos(String arquivo) {

        gravador = new GravadorDeDados(arquivo);
        alunos = gravador.recuperarAlunos();

    }

    public void cadastraAluno(Aluno aluno) throws AlunoJaExisteException {

        if (alunos.containsKey(aluno.getMatricula())) {
            throw new AlunoJaExisteException("Aluno já cadastrado");
        }

        alunos.put(aluno.getMatricula(), aluno);

        salvar();
    }

    public void removeAluno(String matricula) throws AlunoNaoEncontradoException {

        if (!alunos.containsKey(matricula)) {
            throw new AlunoNaoEncontradoException("Aluno não encontrado");
        }

        alunos.remove(matricula);

        salvar();
    }

    public Aluno pesquisaAluno(String matricula) throws AlunoNaoEncontradoException {

        Aluno aluno = alunos.get(matricula);

        if (aluno == null) {
            throw new AlunoNaoEncontradoException("Aluno não encontrado");
        }

        return aluno;
    }

    public HashMap<String, Aluno> getAlunos() {
        return alunos;
    }

    private void salvar() {

        try {
            gravador.salvarAlunos(alunos);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}