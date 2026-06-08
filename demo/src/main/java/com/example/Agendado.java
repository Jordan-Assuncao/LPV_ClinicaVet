package com.example;

public class Agendado implements EstadoAtendimento {

    @Override
    public void iniciar(Atendimento atendimento) {
        atendimento.setEstado(new EmAtendimento());
        atendimento.notificar("Atendimento iniciado");
    }

    @Override
    public void finalizar(Atendimento atendimento) {
        throw new IllegalStateException(
            "Não é possível finalizar um atendimento agendado."
        );
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        atendimento.setEstado(new Cancelado());
        atendimento.notificar("Atendimento cancelado");
    }
}