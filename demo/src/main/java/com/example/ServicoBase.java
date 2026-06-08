package com.example;

public class ServicoBase
        implements ServicoCalculavel {

    private ServicoVeterinario servico;

    public ServicoBase(
            ServicoVeterinario servico) {

        this.servico = servico;
    }

    @Override
    public double getValor() {
        return servico.getValor();
    }

    public ServicoVeterinario getServico() {
        return servico;
    }
}