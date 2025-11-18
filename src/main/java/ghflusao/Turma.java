package ghflusao;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private int idTurma;
    private String semestre;
    private String horario;
    private Professor professor;
    private Disciplina disciplina;
    private List<Aluno> alunos;

    public Turma() {
        this.alunos = new ArrayList<>();
    }

    public Turma(int idTurma, String semestre, String horario, Professor professor, Disciplina disciplina) {
        this.idTurma = idTurma;
        this.semestre = semestre;
        this.horario = horario;
        this.professor = professor;
        this.disciplina = disciplina;
        this.alunos = new ArrayList<>();
    }

    public int getIdTurma() { return idTurma; }
    public void setIdTurma(int idTurma) { this.idTurma = idTurma; }
    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
    public Professor getProfessor() { return professor; }
    public void setProfessor(Professor professor) { this.professor = professor; }
    public Disciplina getDisciplina() { return disciplina; }
    public void setDisciplina(Disciplina disciplina) { this.disciplina = disciplina; }
    public List<Aluno> getAlunos() { return alunos; }
    public void addAluno(Aluno aluno) { this.alunos.add(aluno); }
}
