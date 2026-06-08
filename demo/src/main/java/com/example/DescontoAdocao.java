package com.example;

public class DescontoAdocao
        extends ServicoDecorator {

    public DescontoAdocao(
            ServicoCalculavel servico) {

        super(servico);
    }

    @Override
    public double getValor() {
        return servico.getValor() * 0.9;
    }
}
