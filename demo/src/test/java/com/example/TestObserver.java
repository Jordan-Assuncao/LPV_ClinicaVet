package com.example;

public class TestObserver
        implements ObservadorAtendimento {

    private String ultimaMensagem;

    @Override
    public void atualizar(String mensagem) {
        this.ultimaMensagem = mensagem;
    }

    public String getUltimaMensagem() {
        return ultimaMensagem;
    }
}
