package org.example;

import java.math.BigDecimal;

public class AppBanco {

    public static void main(String[] args) {
        var cliente = new Cliente("Matheus");
        var conta = new Conta(cliente, new BigDecimal("150"));

        var operacao = new OperacaoSaque(conta, new BigDecimal("150"));

        // Desta forma abaixo seria o equivalente a uma pessoa executar a acao do saque e logo em seguida
        // outra pessoa ir executar, para trabalharmos com ambas acontecendo ao mesmo tempo
        // entra o conceito das threads
        // Saque Matheus
            //operacao.executa();
        // Saque Iasmin
            //operacao.executa();

        // Criacao de uma thread para trabalharmos com atividades paralelas, que acontecem ao mesmo tempo
        // Passamos a classe que sera responsavel por executar as acoes em paralelo, nesse caso passamos a classe
        // OperacaoSaque, pois ela contem a nossa operacao de saque

        // Para cada acao que sera executada em paralelo e necessario uma thread,
        // nesse caso queremos executar 2 acoes de saque ao mesmo tempo, entao se tornou necessario
        // criar 2 threads
        Thread saqueMatheus = new Thread(operacao);
        Thread saqueIasmin = new Thread(operacao);

        // Forma de iniciar a execucao das nossas threads, isso vai fazer com que o metodo run dentro de
        // OperacaoSaque seja inicializado/executado
        saqueMatheus.start();
        saqueIasmin.start();

        // Para dizermos ao java que esperem as threads serem executadas para fazermos operacoes porsteriores
        // Utilizamos o metodo join das threads, desta forma tudo o que estiver abaixo do ".join()"
        // Sera executado apenas quando as thread tiverem finalizadas
        try {
            saqueMatheus.join();
            saqueIasmin.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // Exibindo no print a thread que esta sendo criada/executada
        // Nesse caso vai exibir apenas a thread main, que sempre existe nas aplicacoes java
        // Para exibir as novas threads que criamos, esse mesmo sout vou adicionado ao metodo run que esta na classe
        // OperacaoSaque
        System.out.println(Thread.currentThread().getName());
        System.out.println("Saldo final: " + conta.getSaldo());
    }

}
