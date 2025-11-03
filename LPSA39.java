package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA39 - Validar número entre 1 e 5...");
		
		Scanner sc = new Scanner(System.in);
		int numero;
		do {
			System.out.print("Digite um número entre 1 e 5: ");
			numero = sc.nextInt();
		} while (numero < 1 || numero > 5);
		System.out.println("Número válido: " + numero);
		sc.close();
		

	}

}
