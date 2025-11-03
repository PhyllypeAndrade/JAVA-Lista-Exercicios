package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA24 - Verificar se um número é positivo...");
		
		Scanner sc = new Scanner(System.in);
		int n = -1;
		while (n <= 0) {
			System.out.print("Digite um número positivo: ");
			n = sc.nextInt();
		}
		System.out.println("Você digitou um número positivo!");
		sc.close();
		
		

	}

}
