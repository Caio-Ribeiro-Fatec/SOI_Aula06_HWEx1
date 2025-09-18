package view;

/*
 *	Fazer uma aplicação, console, que gerencie a figura abaixo:
 * 	Para tal, usar uma variável sentido, que será alterado pela Thread 
 * 	que controla cada carro com a movimentação do carro.
 * 	Quando a Thread tiver a possibilidade de ser executada, 
 * 	ela deve imprimir em console o sentido que o carro está passando. 
 *	Só pode passar um carro por vez no cruzamento.
 *	Usar threadid() ou getId() para identificar os carros.
 */

import java.util.concurrent.Semaphore;

import controller.Carro;

public class Main {

	public static void main(String[] args) {
		// só um carro por vez
		Semaphore cruzamento = new Semaphore(1);

		// cria carros em sentidos diferentes
		Carro c1 = new Carro("NORTE -> SUL", cruzamento);
		Carro c2 = new Carro("OESTE -> LESTE", cruzamento);
		Carro c3 = new Carro("SUL -> NORTE", cruzamento);
		Carro c4 = new Carro("LESTE -> OESTE", cruzamento);

		// inicia as threads
		c1.start();
		c2.start();
		c3.start();
		c4.start();
    }
}