package Algoritmo_Avancado;

import java.util.Arrays;

public class ListaAlunos {

    static final int quantidade_lista = 2;
    int tamanhoLista = 0;

    Aluno[] lista = new Aluno[quantidade_lista];

    void adicionar(Aluno aluno){
        if(lista.length == tamanhoLista){
            Aluno[] novaLista = new Aluno[quantidade_lista + lista.length];

            for (int i = 0; i < lista.length; i++) {
                novaLista[i] = lista[i];
            }

            lista = novaLista;
        }
        lista[tamanhoLista] = aluno;

        tamanhoLista++;
    }

    void removerAluno(Aluno aluno){
        for (int i = 0; i < tamanhoLista; i++) {
            Aluno a = lista[i];
            if (a != null && a.equals(aluno)) {
                remover(i);
                break;
            } else if (a == null && aluno == null) {
                remover(i);
                break;
            }
        }
    }
    
    void remover(int indice){
        int indiceInicial = indice + 1;

        for (int i = indiceInicial; i < tamanhoLista ; i++) {
            lista[i - 1] = lista[i];
        }

        tamanhoLista--;
        lista[tamanhoLista] = null;
    }
    Aluno obter(int indice){
        return lista[indice];
    }

    int tamanho(){
        return tamanhoLista;
    }


    void ordenar () {
        for (int i = 1; i < tamanhoLista; i++) {
            Aluno alunoPosicaoBase = lista[i];
            int indicePosicaobase = i;

            while (indicePosicaobase > 0){
                int indicePosicaoAnterior = indicePosicaobase - 1;
                Aluno alunoPosicaoAnterior = lista[indicePosicaoAnterior];


                Boolean alunoPosicaoAnteriorVemDepoisDe =
                        alunoPosicaoAnterior == null || alunoPosicaoAnterior.oAlunoVemDepoisDe(alunoPosicaoBase);

                if(alunoPosicaoAnteriorVemDepoisDe){
                    lista[indicePosicaobase] = lista[indicePosicaoAnterior];

                    indicePosicaobase--;
                }
                else {
                    break;
                }
            }
            lista[indicePosicaobase] =alunoPosicaoBase;
        }
    }

    @Override
    public String toString() {
        return "ListaAlunos{" +
                "lista=" + Arrays.toString(lista) +
                ", tamanhoLista=" + tamanhoLista +
                '}';
    }


}
