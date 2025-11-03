package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA03 - Maior de dois números...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite o primeiro número: ");
		int a = sc.nextInt();
		System.out.print("Digite o segundo número: ");
		int b = sc.nextInt();
		if (a > b)
			System.out.println(a + " é maior");
		else
			System.out.println(b + " é maior");
		sc.close();
	}

}
