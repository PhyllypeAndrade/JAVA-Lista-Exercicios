package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA06 - Múltiplo de 3 e/ou 5...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite um número: ");
		int num = sc.nextInt();
		if (num % 3 == 0 && num % 5 == 0)
			System.out.println("Múltiplo de 3 e 5");
		else if (num % 3 == 0)
			System.out.println("Múltiplo de 3");
		else if (num % 5 == 0)
			System.out.println("Múltiplo de 5");
		else
			System.out.println("Não é múltiplo de 3 nem 5");
		sc.close();

	}

}
