package ClearCode;

import java.util.Scanner;

public class Senha {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		System.out.println("Cadastre uma senha que contenha apenas números: ");
		int senhaMestre = ler.nextInt();

		System.out.println("Digite um número para soma: ");
		double primeiroValor = ler.nextDouble();
		System.out.println("Digite outro número para soma: ");
		double segundoValor = ler.nextDouble();

		System.out.println("Digite sua senha para desbloquear a soma: ");
		int senhaTentativa = ler.nextInt();

		double soma = primeiroValor + segundoValor;
		if (senhaTentativa == senhaMestre)
			System.out.println("A soma é: " + soma);
		if (senhaTentativa > senhaMestre || senhaTentativa < senhaMestre)
			System.out.println("Erro! Senha incorreta!");

		ler.close();
	}
}
