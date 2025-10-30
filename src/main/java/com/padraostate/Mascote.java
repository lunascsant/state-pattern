package com.padraostate;

public class Mascote {
    private Estado estado;
    private final String nome;

    public Mascote(String nome) {
        this.nome = nome;
        this.estado = new EstadoFeliz();
    }

    public String play() {
        return estado.play(this);
    }

    public String study() {
        return estado.study(this);
    }

    public String sleep() {
        return estado.sleep(this);
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String getEstadoNome() {
        return estado.nome();
    }

    public String getNome() {
        return nome;
    }
}

