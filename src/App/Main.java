package App;

import Entities.Aluno;

import java.util.*;

import static Entities.Aluno.lerAlunos;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Set<Aluno> alunos = new HashSet<>();

        lerAlunos(sc, "A", alunos);
        lerAlunos(sc, "B", alunos);
        lerAlunos(sc, "C", alunos);

        System.out.println("Total de alunos: " + alunos.size());
        sc.close();
    }
}
