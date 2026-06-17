package ClearCode;

import java.util.Scanner;

public class Multiplos {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		System.out.println("Informe um valor: ");
		double valor = ler.nextDouble();

		if (valor % 5 == 0) {
			System.out.println("O número " + valor + " é multiplo de 5");
		}
		if (valor % 5 >= 1) {
			System.out.println("O número " + valor + " não é multiplo de 5");
		}

		ler.close();
	}
}
