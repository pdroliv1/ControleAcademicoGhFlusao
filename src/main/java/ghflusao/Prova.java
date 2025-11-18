package ghflusao;

import java.util.Date;

public class Prova {
    private int idProva;
    private Date data;
    private double nota;
    private Matricula matricula;

    public Prova() {}

    public Prova(int idProva, Date data, double nota, Matricula matricula) {
        this.idProva = idProva;
        this.data = data;
        this.nota = nota;
        this.matricula = matricula;
    }

    public int getIdProva() { return idProva; }
    public void setIdProva(int idProva) { this.idProva = idProva; }
    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }
    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }
    public Matricula getMatricula() { return matricula; }
    public void setMatricula(Matricula matricula) { this.matricula = matricula; }
}
