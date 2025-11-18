package ghflusao;

import java.util.Date;

public class Main {

    public static void main(String[] args) {

        System.out.println("Iniciando o sistema de controle acadêmico");

        Professor profGeorge = new Professor(1, "George", "Doutor em BD");
        Disciplina discBD = new Disciplina(101, "Banco de Dados", 80);
        Aluno alunoCarlos = new Aluno(501, "Carlos", "123.456.789-00", 789, "Sistemas de Info");

        Turma turmaBD = new Turma(1, "2025.1", "Terça 18:20", profGeorge, discBD);

        Matricula matriculaCarlos = new Matricula(1001, new Date(), alunoCarlos, turmaBD);

        Prova provaAV1 = new Prova(201, new Date(), 0, matriculaCarlos);
        provaAV1.setNota(9.5);

        System.out.println("-------------------------------------------------");
        System.out.println("caso de uso completo:");
        System.out.println("Aluno: " + alunoCarlos.getNome());
        System.out.println("Disciplina: " + turmaBD.getDisciplina().getName());
        System.out.println("Professor: " + turmaBD.getProfessor().getNome());
        System.out.println("Nota na AV1: " + provaAV1.getNota());
        System.out.println("-------------------------------------------------");
    }
}
