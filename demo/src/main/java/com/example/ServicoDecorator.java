package com.example;

public abstract class ServicoDecorator
        implements ServicoCalculavel {

    protected ServicoCalculavel servico;

    public ServicoDecorator(
            ServicoCalculavel servico) {

        this.servico = servico;
    }
}