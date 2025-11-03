package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA23 - Senha correta...");
		
		Scanner sc = new Scanner(System.in);
		final String senhaCorreta = "1234";
		String senha = "";
		while (!senha.equals(senhaCorreta)) {
			System.out.print("Digite a senha: ");
			senha = sc.nextLine();
		}
		System.out.println("Senha correta!");
		sc.close();

	}

}
