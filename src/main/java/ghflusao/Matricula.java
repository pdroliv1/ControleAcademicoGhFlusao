package ghflusao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Matricula {
    private int idMatricula;
    private Date data;
    private Aluno aluno;
    private Turma turma;
    private List<Prova> provas;

    public Matricula() {
        this.provas = new ArrayList<>();
    }

    public Matricula(int idMatricula, Date data, Aluno aluno, Turma turma) {
        this.idMatricula = idMatricula;
        this.data = data;
        this.aluno = aluno;
        this.turma = turma;
        this.provas = new ArrayList<>();
    }

    public int getIdMatricula() { return idMatricula; }
    public void setIdMatricula(int idMatricula) { this.idMatricula = idMatricula; }
    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }
    public Aluno getAluno() { return aluno; }
    public void setAluno(Aluno aluno) { this.aluno = aluno; }
    public Turma getTurma() { return turma; }
    public void setTurma(Turma turma) { this.turma = turma; }
    public List<Prova> getProvas() { return provas; }
    public void addProva(Prova p) { this.provas.add(p); }
}
