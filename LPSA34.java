package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA34 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA34 - Pedir senha até acertar...");
		
		Scanner sc = new Scanner(System.in);
		final String senhaCorreta = "9999";
		String senha;
		do {
			System.out.print("Digite a senha:");
			senha = sc.next();
		} while (!senha.equals(senhaCorreta));
		System.out.println("Acesso liberado!");
		sc.close();

	}

}
