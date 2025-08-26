package org.example;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TesteMultiplasThreads {

    public static void main(String[] args) {

        ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor();

        Instant instantInicio = Instant.now();

        try (ExecutorService e = executorService) {
            for (int i = 1; i <= 50000; i++) {
                var tarefa = new ExecutorTarefa();
                e.execute(tarefa);
            }
        }

        Instant instantFim = Instant.now();

        Duration duration = Duration.between(instantInicio, instantFim);
        System.out.println("Tempo de execucao das tarefas: " + duration.getSeconds());

    }

}
