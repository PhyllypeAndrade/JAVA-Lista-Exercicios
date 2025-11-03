package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA27 - Quantidade de números ímpares digitados...");
		
		Scanner sc = new Scanner(System.in);
		int countImpar = 0, num, i = 0;
		while (i < 10) {
			System.out.print("Digite um número: ");
			num = sc.nextInt();
			if (num % 2 !=0)
				countImpar++;
			i++;
		}
		System.out.println("Quantidade de números ímpares: " + countImpar);
		sc.close();

	}

}
