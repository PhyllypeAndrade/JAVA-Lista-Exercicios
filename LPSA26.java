package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA26 - Número primo com while...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite um número: ");
		int n = sc.nextInt();
		int i = 2, divisores = 0;
		while (i <= n / 2) {
			if (n % i == 0) divisores++;
			i++;
		}
		if (n > 1 && divisores == 0)
			System.out.println(n + " é primo.");
		else
			System.out.println(n + " não é primo.");
		sc.close();
		

	}

}
