package com.padraostate;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MascoteTest {

    @Test
    void inicialmenteFelizAoCriarMascote() {
        Mascote m = new Mascote("Caramelo");
        assertEquals("Feliz", m.getEstadoNome());
    }

    @Test
    void brincarTransitaParaCansado() {
        Mascote m = new Mascote("Luna");
        String msg = m.play();
        assertEquals("Luna brinca alegremente e fica cansado", msg);
        assertEquals("Cansado", m.getEstadoNome());
    }

    @Test
    void cansadoNaoBrincaPodeEstudarOuDormir() {
        Mascote m = new Mascote("Bento");
        m.play();
        String recusa = m.play();
        assertEquals("Bento está muito cansado para brincar", recusa);
        assertEquals("Cansado", m.getEstadoNome());

        String estudo = m.study();
        assertEquals("Bento encontra motivação e começa a estudar", estudo);
        assertEquals("Estudioso", m.getEstadoNome());

        m = new Mascote("Zeca");
        m.play();
        String dorme = m.sleep();
        assertEquals("Zeca dorme profundamente e vai para o estado Dormindo", dorme);
        assertEquals("Dormindo", m.getEstadoNome());
    }

    @Test
    void estudiosoPodeFazerPausaOuDormir() {
        Mascote m = new Mascote("Nina");
        m.study();
        assertEquals("Estudioso", m.getEstadoNome());

        String foco = m.study();
        assertEquals("Nina está concentrado nos estudos", foco);
        assertEquals("Estudioso", m.getEstadoNome());

        String pausa = m.play();
        assertEquals("Nina faz uma pausa e brinca energizado", pausa);
        assertEquals("Feliz", m.getEstadoNome());

        m.study();
        String sono = m.sleep();
        assertEquals("Nina dorme para consolidar o aprendizado", sono);
        assertEquals("Dormindo", m.getEstadoNome());
    }

    @Test
    void dormindoDespertaParaBrincarOuEstudar() {
        Mascote m = new Mascote("Rex");
        m.play();
        m.sleep();
        assertEquals("Dormindo", m.getEstadoNome());

        String acordaBrinca = m.play();
        assertEquals("Rex acorda, espreguiça e começa a brincar feliz", acordaBrinca);
        assertEquals("Feliz", m.getEstadoNome());

        m.play();
        m.sleep();
        String acordaEstuda = m.study();
        assertEquals("Rex acorda e começa a estudar renovado", acordaEstuda);
        assertEquals("Estudioso", m.getEstadoNome());
    }
}
