package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA15 - Fatorial de um número...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite um número: ");
		int n = sc.nextInt();
		int fat = 1;
		for (int i = 1; i <= n; i++) {
			fat *= i;
		}
        System.out.println("Fatorial: " + fat);
        sc.close();
	}

}
