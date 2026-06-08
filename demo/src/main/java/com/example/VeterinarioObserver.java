package com.example;

public class VeterinarioObserver
        implements ObservadorAtendimento {

    @Override
    public void atualizar(String mensagem) {
        if(mensagem.contains("cancelado")) {
            System.out.println(
                "Veterinário avisado."
            );
        }
    }
}