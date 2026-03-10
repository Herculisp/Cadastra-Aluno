import java.io.*;
import java.util.HashMap;

public class GravadorDeDados {

    private String arquivo;

    public GravadorDeDados(String arquivo) {
        this.arquivo = arquivo;
    }

    public void salvarAlunos(HashMap<String, Aluno> alunos) throws IOException {

        ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(arquivo)
        );

        out.writeObject(alunos);
        out.close();
    }

    public HashMap<String, Aluno> recuperarAlunos() {

        try {

            ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream(arquivo)
            );

            HashMap<String, Aluno> alunos = (HashMap<String, Aluno>) in.readObject();

            in.close();

            return alunos;

        } catch (IOException | ClassNotFoundException e) {

            return new HashMap<>();
        }

    }
}