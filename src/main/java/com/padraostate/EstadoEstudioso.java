package com.padraostate;

public class EstadoEstudioso implements Estado {

    @Override
    public String play(Mascote mascote) {
        mascote.setEstado(new EstadoFeliz());
        return mascote.getNome() + " faz uma pausa e brinca energizado";
    }

    @Override
    public String study(Mascote mascote) {
        return mascote.getNome() + " está concentrado nos estudos";
    }

    @Override
    public String sleep(Mascote mascote) {
        mascote.setEstado(new EstadoDormindo());
        return mascote.getNome() + " dorme para consolidar o aprendizado";
    }

    @Override
    public String nome() {
        return "Estudioso";
    }
}

