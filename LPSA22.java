package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA22 - Soma de números até digitar zero...");
		
		Scanner sc = new Scanner(System.in);
		int soma = 0;
		System.out.print("Digite um número (0 para sair): ");
		int n = sc.nextInt();
		while (n != 0) {
			soma += n;
			System.out.print("Digite um número (0 para sair): ");
			n = sc.nextInt();
		}
		System.out.println("Soma: " + soma);
		sc.close();

	}

}
