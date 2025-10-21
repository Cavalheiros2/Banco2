package fag;

import java.util.Scanner;
import fag.Objetos.ContaBancaria;

public class Caixa {
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		ContaBancaria titularum =new ContaBancaria();
		
		System.out.println("Digite o nome do titular");
		titularum.setTitular(ler.nextLine());
		System.out.println("Digite uma quantia que deseja depositar");
		titularum.depositar(ler.nextDouble());
		System.out.println("Digite quanto deseja sacar");
		titularum.sacar(ler.nextDouble());
		
		System.out.printf("%.2f",titularum.getSaldo());
	}

}
