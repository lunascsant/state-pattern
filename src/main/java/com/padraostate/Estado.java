package com.padraostate;

public interface Estado {
    String play(Mascote mascote);
    String study(Mascote mascote);
    String sleep(Mascote mascote);
    String nome();
}

