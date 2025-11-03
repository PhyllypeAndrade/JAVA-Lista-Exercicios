package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA04 - Pode votar?...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite a idade: ");
		int idade = sc.nextInt();
		if (idade >= 16)
			System.out.println("Pode votar");
		else
			System.out.println("Não pode votar");
		sc.close();

	}

}
