package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA07 - Triângulo válido...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite os lados a, b, c: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		if (a < b + c && b < a + c && c < a + b)
			System.out.println("Triângulo válido");
		else
			System.out.println("Não é triângulo");
		sc.close();

	}

}
