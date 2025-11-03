package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA38 - Confirmar saída com 's'...");
		
		Scanner sc = new Scanner(System.in);
		char sair;
		do {
			System.out.println("MENU");
			System.out.println("1 - Opção 1");
			System.out.println("2 - Opção 2");
			System.out.println("3 - Opção 3");
			System.out.print("Deseja sair? (s para sair, qualquer outra tecla para continuar): ");
			sair = sc.next().charAt(0);
		} while (sair != 's' && sair != 'S');
		System.out.println("Programa encerrado!");
		sc.close();

	}

}
