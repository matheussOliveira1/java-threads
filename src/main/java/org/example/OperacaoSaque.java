package org.example;

import java.math.BigDecimal;

// Para utilizarmos uma thread, e necessario que nossa classe que contem as funcoes que serao executadas em paralelo
// Implemente Runnable, para que assim sejamos capazes de atribuir o metodo/codigo que podera
// ser executado em paralelo
public class OperacaoSaque implements Runnable {

    private Conta conta;
    private BigDecimal valor;

    public OperacaoSaque(Conta conta, BigDecimal valor) {
        this.conta = conta;
        this.valor = valor;
    }

    // Esta palavra reservada synchronized e necessaria na utilizacao de threads para dizer ao java algo como:
    // A thread que iniciar primeiro, vai executar todo o metodo e depois a proxima thread enfim vai executar tambem
    // Serve para dizer ao java que ele deve aguardar uma thread finalizar para que a proxima possa executar tambem
    // Isso garante integridade nos dados quando por exemplo estamos fazendo um saque de dinheiro
    // Duas pessoas nao podem sacar na mesma maquina/conta ao mesmo tempo
    // Vale ressaltar que isso se aplica quando as threads utilizam as mesmas operacoes/variaveis, que foi o case da aula
    public synchronized void executa() {
        System.out.println("Iniciando operação de saque.");
        var saldoAtual = conta.getSaldo();

        if (saldoAtual.compareTo(valor) >= 0) {
            System.out.println("Debitando valor da conta");
            conta.debitaSaldo(valor);
            System.out.println("Saldo atual: " +conta.getSaldo());
        }
        System.out.println("Finalizando operação de saque.");
    }

    // Forma de dizer aos threads qual acao queremos ter a liberdade de executar paralelamente
    // Aqui neste caso colocamos a acao de saquew
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
        executa();
    }
}
