package ghflusao;

import java.util.ArrayList;
import java.util.List;

public class Professor {
    private int idProfessor;
    private String nome;
    private String especialidade;
    private List<Turma> turmas;

    public Professor() {
        this.turmas = new ArrayList<>();
    }

    public Professor(int idProfessor, String nome, String especialidade) {
        this.idProfessor = idProfessor;
        this.nome = nome;
        this.especialidade = especialidade;
        this.turmas = new ArrayList<>();
    }

    public int getIdProfessor() { return idProfessor; }
    public void setIdProfessor(int idProfessor) { this.idProfessor = idProfessor; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public List<Turma> getTurmas() { return turmas; }
    public void addTurma(Turma t) { this.turmas.add(t); }
}
