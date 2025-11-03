package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA25 - Tabuada com while...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite um número: ");
		int n = sc.nextInt();
		int i = 1;
		while (i <= 10) {
			System.out.println(n + " x " + i + " = " + (n * i));
			i++;
		}
		sc.close();

	}

}
