package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA37 - Soma até o número ser múltiplo de 10...");
		
		Scanner sc = new Scanner(System.in);
		int soma = 0;
		int n;
		do {
			System.out.print("Digite um número: ");
			n = sc.nextInt();
			soma += n;
		} while (n % 10 != 0);
		System.out.println("Soma total dos números digitados: " + soma);
		sc.close();

	}

}
