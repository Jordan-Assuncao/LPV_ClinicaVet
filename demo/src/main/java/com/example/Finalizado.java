package com.example;

public class Finalizado implements EstadoAtendimento {

    @Override
    public void iniciar(Atendimento atendimento) {
        throw new IllegalStateException("Já finalizado");
    }

    @Override
    public void finalizar(Atendimento atendimento) {
        throw new IllegalStateException("Já finalizado");
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        throw new IllegalStateException(
            "Atendimento finalizado não pode ser cancelado"
        );
    }
}
