package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA05 - Notas e aprovação...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite a nota: ");
		double nota = sc.nextDouble();
		if (nota >= 6)
			System.out.println("Aprovado");
		else
			System.out.println("Reprovado");
		sc.close();

	}

}
