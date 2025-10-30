package com.padraostate;

public class EstadoDormindo implements Estado {

    @Override
    public String play(Mascote mascote) {
        mascote.setEstado(new EstadoFeliz());
        return mascote.getNome() + " acorda, espreguiça e começa a brincar feliz";
    }

    @Override
    public String study(Mascote mascote) {
        mascote.setEstado(new EstadoEstudioso());
        return mascote.getNome() + " acorda e começa a estudar renovado";
    }

    @Override
    public String sleep(Mascote mascote) {
        return mascote.getNome() + " continua dormindo profundamente";
    }

    @Override
    public String nome() {
        return "Dormindo";
    }
}

