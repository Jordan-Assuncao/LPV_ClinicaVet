package com.example;

public class ServicoVeterinario
        implements ServicoCalculavel {

    private String descricao;
    private double valor;

    public ServicoVeterinario(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public double getValor() {
        return valor;
    }
}