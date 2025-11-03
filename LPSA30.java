package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA30 - Menu até escolher sair...");
		
		Scanner sc = new Scanner(System.in);
		int opcao = 0;
		while (opcao != 9) {
			System.out.println("1 - Opção 1");
			System.out.println("2 - Opção 2");
			System.out.println("9 - Sair");
			System.out.print("Escolha uma opção: ");
			opcao = sc.nextInt();
			if (opcao == 1)
				System.out.println("Você escolheu Opção 1.");
			else if (opcao == 2)
				System.out.println("Você escolheu Opção 2.");
			else if (opcao != 9)
				System.out.println("Opção inválida.");
				}
		System.out.println("Programa encerrado.");
		sc.close();

	}

}
