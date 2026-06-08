package com.example;

public class BanhoPosConsulta
        extends ServicoDecorator {

    public BanhoPosConsulta(
            ServicoCalculavel servico) {

        super(servico);
    }

    @Override
    public double getValor() {
        return servico.getValor() + 30;
    }
}