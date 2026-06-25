package Algoritmo_Avancado;

public class Aluno {

    private String nome;

    public Aluno(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    boolean oAlunoVemDepoisDe(Aluno aluno){
        if (aluno == null) {
            return false;
        }
        return nome.compareTo(aluno.nome) > 0;
    }
    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                '}';
    }
}
