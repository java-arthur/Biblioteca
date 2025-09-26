package br.com.senai.infoa.biblioteca.models;

public class CopiaLivro {
    private String codigoCopia;
    private Livro livro;
    private String estadoConservacao;
    private boolean disponivel;
    private boolean danificado;

    public CopiaLivro() {}

    public CopiaLivro(String codigoCopia, Livro livro, String estadoConservacao, boolean disponivel, boolean danificado) {
        this.codigoCopia = codigoCopia;
        this.livro = livro;
        this.estadoConservacao = estadoConservacao;
        this.disponivel = disponivel;
        this.danificado = danificado;
    }

    public String getCodigoCopia() {
        return codigoCopia;
    }

    public void setCodigoCopia(String codigoCopia) {
        this.codigoCopia = codigoCopia;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public String getEstadoConservacao() {
        return estadoConservacao;
    }

    public void setEstadoConservacao(String estadoConservacao) {
        this.estadoConservacao = estadoConservacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public boolean isDanificado() {
        return danificado;
    }

    public void setDanificado(boolean danificado) {
        this.danificado = danificado;
    }

}