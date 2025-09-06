package Entities;

import java.util.Objects;
import java.util.Scanner;
import java.util.Set;

public class Aluno {
    private int codAluno;

    public Aluno(int codAluno) {
        this.codAluno = codAluno;
    }

    public int getCodAluno() {
        return codAluno;
    }

    public void setCodAluno(int codAluno) {
        this.codAluno = codAluno;
    }

    public static void lerAlunos(Scanner sc, String curso, Set<Aluno> alunos){
        System.out.print("Quantos estudantes possui o curso " + curso + "? ");
        int numEstudantes = sc.nextInt();
        for (int i = 1; i <= numEstudantes; i++) {
            System.out.print("Entre com o código do estudante " + i + ": ");
            int codAluno = sc.nextInt();
            alunos.add(new Aluno(codAluno));
        }

    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Aluno aluno = (Aluno) o;
        return codAluno == aluno.codAluno;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codAluno);
    }
}
