package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA08 - Login simples...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite o usuário: ");
		String usuario = sc.next();
		System.out.print("Digite a senha: ");
		String senha = sc.next();
		if (usuario.equals("admin") && senha.equals("1234"))
			System.out.println("Login bem sucedido");
		else
			System.out.println("Login falhou");
		sc.close();
		

	}

}
