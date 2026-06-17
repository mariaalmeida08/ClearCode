package ClearCode;

import java.util.Scanner;

public class JuntaVetores {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		int vetorA[] = new int[2];
		int vetorB[] = new int[2];
		int vetorC[] = new int[4];

		for (int i = 0; i < 4; i++) {

			if (i < 2) {
				System.out.println("Informe o valor " + (i + 1) + "° para o Vetor A: ");
				vetorA[i] = ler.nextInt();
				vetorC[i] = vetorA[i];

				System.out.println("Informe o valor " + (i + 1) + "° para o Vetor B: ");
				vetorB[i] = ler.nextInt();
				vetorC[i + 2] = vetorB[i];
			}

			System.out.println("Posição " + i + "°: " + vetorC[i]);
		}

		ler.close();
	}
}
