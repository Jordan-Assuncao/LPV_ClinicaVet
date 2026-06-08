package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AtendimentoTest {

    @Test
    public void devePermitirMudancaValidaDeSituacao() {

        Tutor tutor =
                new Tutor("João", "99999-9999");

        Animal animal =
                new Animal("Rex", "Cachorro", false);

        ServicoVeterinario consulta =
                new ServicoVeterinario(
                        "Consulta",
                        100.0);

        Atendimento atendimento =
                new Atendimento(
                        tutor,
                        animal,
                        new ServicoBase(consulta));

        atendimento.iniciar();
        atendimento.finalizar();

        assertTrue(
                atendimento.getEstado()
                        instanceof Finalizado);
    }

    @Test
    public void deveLancarExcecaoParaMudancaInvalida() {

        Tutor tutor =
                new Tutor("João", "99999-9999");

        Animal animal =
                new Animal("Rex", "Cachorro", false);

        ServicoVeterinario consulta =
                new ServicoVeterinario(
                        "Consulta",
                        100.0);

        Atendimento atendimento =
                new Atendimento(
                        tutor,
                        animal,
                        new ServicoBase(consulta));

        assertThrows(
                IllegalStateException.class,
                atendimento::finalizar
        );
    }

    @Test
    public void deveEnviarAvisoAutomaticamente() {

        Tutor tutor =
                new Tutor("João", "99999-9999");

        Animal animal =
                new Animal("Rex", "Cachorro", false);

        ServicoVeterinario consulta =
                new ServicoVeterinario(
                        "Consulta",
                        100.0);

        Atendimento atendimento =
                new Atendimento(
                        tutor,
                        animal,
                        new ServicoBase(consulta));

        TestObserver observer =
                new TestObserver();

        atendimento.adicionarObservador(observer);

        atendimento.iniciar();

        assertEquals(
                "Atendimento iniciado",
                observer.getUltimaMensagem());
    }

    @Test
    public void deveCalcularValorFinalComMultiplasRegras() {

        ServicoVeterinario consulta =
                new ServicoVeterinario(
                        "Consulta",
                        100.0);

        ServicoCalculavel servico =
                new ServicoBase(consulta);

        servico =
                new TaxaDomiciliar(servico);

        servico =
                new BanhoPosConsulta(servico);

        servico =
                new DescontoAdocao(servico);

        assertEquals(
                162.0,
                servico.getValor(),
                0.01);
    }
}