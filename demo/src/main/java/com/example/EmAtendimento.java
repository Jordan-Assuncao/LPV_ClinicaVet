package com.example;

public class EmAtendimento implements EstadoAtendimento {

    @Override
    public void iniciar(Atendimento atendimento) {
        throw new IllegalStateException(
            "Atendimento já iniciado."
        );
    }

    @Override
    public void finalizar(Atendimento atendimento) {
        atendimento.setEstado(new Finalizado());
        atendimento.notificar("Atendimento finalizado");
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        throw new IllegalStateException(
            "Não é possível cancelar."
        );
    }
}
