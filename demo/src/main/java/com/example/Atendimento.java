package com.example;

import java.util.ArrayList;
import java.util.List;

public class Atendimento {

    private Tutor tutor;
    private Animal animal;

    private EstadoAtendimento estado;

    private ServicoCalculavel servico;

    private List<ObservadorAtendimento> observadores = new ArrayList<>();

    public Atendimento(Tutor tutor,
            Animal animal,
            ServicoCalculavel servico) {

        this.tutor = tutor;
        this.animal = animal;
        this.servico = servico;

        this.estado = new Agendado();
    }

    public Tutor getTutor() {
        return tutor;
    }

    public Animal getAnimal() {
        return animal;
    }

    public double getValorFinal() {
        return servico.getValor();
    }

    public void adicionarObservador(
            ObservadorAtendimento obs) {

        observadores.add(obs);
    }

    public void notificar(String mensagem) {

        for (ObservadorAtendimento obs : observadores) {

            obs.atualizar(mensagem);
        }
    }

    public void iniciar() {
        estado.iniciar(this);
    }

    public void finalizar() {
        estado.finalizar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }

    public EstadoAtendimento getEstado() {
        return estado;
    }

    public void setEstado(
            EstadoAtendimento estado) {

        this.estado = estado;
    }
}