package br.com.senai.infoa.biblioteca.models;

public abstract class Usuario {
    private String nomeCompleto;
    private String identificador;
    private String contato;
    private boolean cadastroAtivo;
    private boolean possuiPendencias;

    public Usuario() {}

    public Usuario(String nomeCompleto, String identificador, String contato, boolean cadastroAtivo, boolean possuiPendencias) {
        this.nomeCompleto = nomeCompleto;
        this.identificador = identificador;
        this.contato = contato;
        this.cadastroAtivo = cadastroAtivo;
        this.possuiPendencias = possuiPendencias;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public boolean isCadastroAtivo() {
        return cadastroAtivo;
    }

    public void setCadastroAtivo(boolean cadastroAtivo) {
        this.cadastroAtivo = cadastroAtivo;
    }

    public boolean isPossuiPendencias() {
        return possuiPendencias;
    }

    public void setPossuiPendencias(boolean possuiPendencias) {
        this.possuiPendencias = possuiPendencias;
    }

}
