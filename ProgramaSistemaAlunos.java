import javax.swing.JOptionPane;

public class ProgramaSistemaAlunos {

    public static void main(String[] args) {

        SistemaAlunos sistema = new SistemaAlunos();

        boolean continuar = true;

        while (continuar) {

            String menu = JOptionPane.showInputDialog(
                    "SISTEMA DE ALUNOS\n\n" +
                            "1 - Cadastrar aluno\n" +
                            "2 - Pesquisar aluno\n" +
                            "3 - Remover aluno\n" +
                            "4 - Sair\n\n" +
                            "Escolha uma opção:"
            );

            if (menu == null) {
                break;
            }

            try {

                int opcao = Integer.parseInt(menu);

                switch (opcao) {

                    case 1:
                        cadastrarAluno(sistema);
                        break;

                    case 2:
                        pesquisarAluno(sistema);
                        break;

                    case 3:
                        removerAluno(sistema);
                        break;

                    case 4:
                        continuar = false;
                        JOptionPane.showMessageDialog(null, "Encerrando sistema...");
                        break;

                    default:
                        JOptionPane.showMessageDialog(null, "Opção inválida");

                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(null, "Digite apenas números");

            }

        }

    }

    private static void cadastrarAluno(SistemaAlunos sistema) {

        try {

            String matricula = JOptionPane.showInputDialog("Digite a matrícula:");
            String nome = JOptionPane.showInputDialog("Digite o nome:");
            int idade = Integer.parseInt(JOptionPane.showInputDialog("Digite a idade:"));

            Aluno aluno = new Aluno(matricula, nome, idade);

            sistema.cadastraAluno(aluno);

            JOptionPane.showMessageDialog(null, "Aluno cadastrado com sucesso!");

        } catch (AlunoJaExisteException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Erro ao cadastrar aluno");

        }
    }

    private static void pesquisarAluno(SistemaAlunos sistema) {

        try {

            String matricula = JOptionPane.showInputDialog("Digite a matrícula:");

            Aluno aluno = sistema.pesquisaAluno(matricula);

            JOptionPane.showMessageDialog(null,
                    "Aluno encontrado:\n\n" +
                            "Nome: " + aluno.getNome() +
                            "\nIdade: " + aluno.getIdade()
            );

        } catch (AlunoNaoEncontradoException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        }

    }

    private static void removerAluno(SistemaAlunos sistema) {

        try {

            String matricula = JOptionPane.showInputDialog("Digite a matrícula:");

            sistema.removeAluno(matricula);

            JOptionPane.showMessageDialog(null, "Aluno removido com sucesso!");

        } catch (AlunoNaoEncontradoException e) {

            JOptionPane.showMessageDialog(null, e.getMessage());

        }

    }
}