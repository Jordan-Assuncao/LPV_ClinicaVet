package com.example;

public class TutorObserver implements ObservadorAtendimento {

    @Override
    public void atualizar(String mensagem) {
        System.out.println(
            "Tutor recebeu aviso: " + mensagem
        );
    }
}