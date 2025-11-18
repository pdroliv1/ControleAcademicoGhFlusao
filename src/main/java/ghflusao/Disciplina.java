package ghflusao;

import java.util.ArrayList;
import java.util.List;

public class Disciplina {
    private int idDisciplina;
    private String name;
    private int cargaHoraria;
    private List<Turma> turmas;

    public Disciplina() {
        this.turmas = new ArrayList<>();
    }

    public Disciplina(int idDisciplina, String name, int cargaHoraria) {
        this.idDisciplina = idDisciplina;
        this.name = name;
        this.cargaHoraria = cargaHoraria;
        this.turmas = new ArrayList<>();
    }

    public int getIdDisciplina() { return idDisciplina; }
    public void setIdDisciplina(int idDisciplina) { this.idDisciplina = idDisciplina; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(int cargaHoraria) { this.cargaHoraria = cargaHoraria; }
    public List<Turma> getTurmas() { return turmas; }
    public void addTurma(Turma t) { this.turmas.add(t); }
}
