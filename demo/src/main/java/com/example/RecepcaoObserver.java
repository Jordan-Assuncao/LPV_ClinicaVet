package com.example;

public class RecepcaoObserver
        implements ObservadorAtendimento {

    @Override
    public void atualizar(String mensagem) {
        if(mensagem.contains("finalizado")) {
            System.out.println(
                "Recepção avisada."
            );
        }
    }
}