package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA33 - Menu com opção de sair...");
		
		Scanner sc = new Scanner(System.in);
		int opcao;
		do {
			System.out.println("MENU");
			System.out.println("1 - Mensagem");
			System.out.println("2 - Sair");
			System.out.print("Escolha uma opção: ");
			opcao = sc.nextInt();
		} while (opcao != 2);
		System.out.println("Programa encerrado!");
		sc.close();

	}

}
