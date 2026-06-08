package com.example;

public class TaxaDomiciliar
        extends ServicoDecorator {

    public TaxaDomiciliar(
            ServicoCalculavel servico) {

        super(servico);
    }

    @Override
    public double getValor() {
        return servico.getValor() + 50;
    }
}
