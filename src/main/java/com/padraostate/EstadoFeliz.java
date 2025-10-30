package com.padraostate;

public class EstadoFeliz implements Estado {

    @Override
    public String play(Mascote mascote) {
        mascote.setEstado(new EstadoCansado());
        return mascote.getNome() + " brinca alegremente e fica cansado";
    }

    @Override
    public String study(Mascote mascote) {
        mascote.setEstado(new EstadoEstudioso());
        return mascote.getNome() + " estuda com curiosidade";
    }

    @Override
    public String sleep(Mascote mascote) {
        mascote.setEstado(new EstadoFeliz());
        return mascote.getNome() + " tira um cochilo curto e continua feliz";
    }

    @Override
    public String nome() {
        return "Feliz";
    }
}

