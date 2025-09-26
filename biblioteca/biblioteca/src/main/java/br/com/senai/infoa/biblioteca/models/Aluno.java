package br.com.senai.infoa.biblioteca.models;

public class Aluno extends Usuario {
    private String turma;
    private String curso;
    private int anoIngresso;
    private String nivelEnsino;
    private String turno;

    public Aluno() {}

    public Aluno(String nomeCompleto, String identificador, String contato, boolean cadastroAtivo, boolean possuiPendencias,
                 String turma, String curso, int anoIngresso, String nivelEnsino, String turno) {
        super(nomeCompleto, identificador, contato, cadastroAtivo, possuiPendencias);
        this.turma = turma;
        this.curso = curso;
        this.anoIngresso = anoIngresso;
        this.nivelEnsino = nivelEnsino;
        this.turno = turno;
    }

    public String getTurma() {
        return turma;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getAnoIngresso() {
        return anoIngresso;
    }

    public void setAnoIngresso(int anoIngresso) {
        this.anoIngresso = anoIngresso;
    }

    public String getNivelEnsino() {
        return nivelEnsino;
    }

    public void setNivelEnsino(String nivelEnsino) {
        this.nivelEnsino = nivelEnsino;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

}