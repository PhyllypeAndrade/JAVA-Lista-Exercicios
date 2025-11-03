package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA29 - Número positivo obrigatório...");
		
		Scanner sc = new Scanner(System.in);
		int n;
		do {
			System.out.print("Digite um número positivo (maior que zero): ");
			n = sc.nextInt();
		} while (n <= 0);
		System.out.println("Número positivo digitado: " + n);
		sc.close();

	}

}
