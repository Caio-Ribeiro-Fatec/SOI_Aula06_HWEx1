package controller;

import java.util.concurrent.Semaphore;

public class Carro extends Thread{
    private String sentido;
    private Semaphore cruzamento;

    public Carro(String sentido, Semaphore cruzamento) {
        this.sentido = sentido;
        this.cruzamento = cruzamento;
    }

    @Override
    public void run() {
        try {
            // tenta entrar no cruzamento
            cruzamento.acquire();

            System.out.println("Carro " + this.getId() + " está passando no sentido: " + sentido);

            Thread.sleep(1000);

            System.out.println("Carro " + this.getId() + " saiu do cruzamento.");

            cruzamento.release();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
