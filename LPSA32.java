package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA32 - Tabuada de um número...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite um número:");
		int n = sc.nextInt();
		int i = 1;
		do {
			System.out.println(n + " x " + i + " = " + (n*i));
			i++;
		} while (i <= 10);
		sc.close();
	}

}
