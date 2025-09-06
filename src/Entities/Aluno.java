package Entities;

import java.util.Objects;

public class Cursos {
    private int codAluno;

    public Cursos(int codAluno) {
        this.codAluno = codAluno;
    }

    public int getCodAluno() {
        return codAluno;
    }

    public void setCodAluno(int codAluno) {
        this.codAluno = codAluno;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cursos cursos = (Cursos) o;
        return codAluno == cursos.codAluno;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codAluno);
    }
}
