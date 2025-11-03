package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA29 - Contar dígitos de um número...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite um número: ");
		int n = sc.nextInt();
		int count = 0;
		int num = Math.abs(n);
		if(num == 0) count = 1;
		while (num > 0) {
			count++;
			num /= 10; 
		}
		System.out.println("Quantidade de dígitos: " + count);
		sc.close();

	}

}
