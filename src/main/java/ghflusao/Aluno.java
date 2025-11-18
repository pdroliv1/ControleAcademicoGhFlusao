package ghflusao;

import java.util.ArrayList;
import java.util.List;

public class Aluno {
    private int idAluno;
    private String nome;
    private String cpf;
    private int matricula;
    private String curso;
    private List<Matricula> matriculas;

    public Aluno() {
        this.matriculas = new ArrayList<>();
    }

    public Aluno(int idAluno, String nome, String cpf, int matricula, String curso) {
        this.idAluno = idAluno;
        this.nome = nome;
        this.cpf = cpf;
        this.matricula = matricula;
        this.curso = curso;
        this.matriculas = new ArrayList<>();
    }

    public int getIdAluno() { return idAluno; }
    public void setIdAluno(int idAluno) { this.idAluno = idAluno; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public int getMatricula() { return matricula; }
    public void setMatricula(int matricula) { this.matricula = matricula; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
    public List<Matricula> getMatriculas() { return matriculas; }
    public void addMatricula(Matricula m) { this.matriculas.add(m); }
}
