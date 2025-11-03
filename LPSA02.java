package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA02 - Par ou ímpar...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite um número: ");
		int num = sc.nextInt();
		if (num % 2 == 0)
			System.out.println("Par");
		else
			System.out.println("Ímpar");
		sc.close();
		
	}

}
