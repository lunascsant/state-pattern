package com.padraostate;

public class EstadoCansado implements Estado {

    @Override
    public String play(Mascote mascote) {
        return mascote.getNome() + " está muito cansado para brincar";
    }

    @Override
    public String study(Mascote mascote) {
        mascote.setEstado(new EstadoEstudioso());
        return mascote.getNome() + " encontra motivação e começa a estudar";
    }

    @Override
    public String sleep(Mascote mascote) {
        mascote.setEstado(new EstadoDormindo());
        return mascote.getNome() + " dorme profundamente e vai para o estado Dormindo";
    }

    @Override
    public String nome() {
        return "Cansado";
    }
}

