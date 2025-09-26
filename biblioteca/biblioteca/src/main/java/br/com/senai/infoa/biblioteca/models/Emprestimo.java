package br.com.senai.infoa.biblioteca.models;

import java.time.LocalDate;

public class Emprestimo {
    private Usuario usuario;
    private CopiaLivro copia;
    private LocalDate dataRetirada;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataRealDevolucao;

    public Emprestimo() {}

    public Emprestimo(Usuario usuario, CopiaLivro copia, LocalDate dataRetirada, LocalDate dataPrevistaDevolucao, LocalDate dataRealDevolucao) {
        this.usuario = usuario;
        this.copia = copia;
        this.dataRetirada = dataRetirada;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.dataRealDevolucao = dataRealDevolucao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public CopiaLivro getCopia() {
        return copia;
    }

    public void setCopia(CopiaLivro copia) {
        this.copia = copia;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(LocalDate dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public void setDataPrevistaDevolucao(LocalDate dataPrevistaDevolucao) {
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    public LocalDate getDataRealDevolucao() {
        return dataRealDevolucao;
    }

    public void setDataRealDevolucao(LocalDate dataRealDevolucao) {
        this.dataRealDevolucao = dataRealDevolucao;
    }

}
