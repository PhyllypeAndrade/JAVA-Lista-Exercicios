package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA20 - Números de Fibonacci (n termos)...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Quantos termos de Fibonacci? ");
		int n = sc.nextInt();
		int a = 0, b = 1;
		for (int i = 0; i < n; i++) {
			System.out.println(a + " ");
			int prox = a + b;
			a = b;
			b = prox;
		}
		sc.close();

	}

}
