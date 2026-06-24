import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AlgoritmoAvancado {

    public static void main(String[] args) {
        ListaAlunos listaAlunos = new ListaAlunos();

        Aluno aluno1 = new Aluno("Tifa");
        listaAlunos.adicionar(aluno1);

        Aluno aluno2 = new Aluno("Cloud");
        listaAlunos.adicionar(aluno2);

        Aluno aluno3 = new Aluno("Sephiroth");
        listaAlunos.adicionar(aluno3);

        Aluno aluno4 = new Aluno("Nes");
        listaAlunos.adicionar(aluno4);

        Aluno aluno5 = new Aluno("Falcon");
        listaAlunos.adicionar(aluno5);

        iterar(listaAlunos);
        listaAlunos.removerAluno(aluno3);
        iterar(listaAlunos);
        listaAlunos.ordenar();
        iterar(listaAlunos);
    }

    static void iterar(ListaAlunos listaAlunos){
        for (int i = 0; i < listaAlunos.tamanho() ; i++) {
            Aluno a = listaAlunos.obter(i);
            if (a != null){
                System.out.println("Aluno: " + a.getNome());
            } else{
                System.out.println("Aluno sem nome.");
            }
        }
        System.out.println("------------------------------------");
    }
}
