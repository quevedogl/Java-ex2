package Exercicio01;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Aluno> alunos = new ArrayList<>();

        alunos.add(new Aluno("1234", "quevedo", "curso1"));
        alunos.add(new Aluno("567", "haelyton", "curso2"));
        alunos.add(new Aluno("8910", "moacir", "curs3"));

        System.out.println(alunos.toString());
    }
}
