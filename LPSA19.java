package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA19 - Verificar se um número é primo...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite um número: ");
		int n = sc.nextInt();
		int cont = 0;
		for(int i = 1; i <= n; i++) {
			if(n % i == 0) {
				cont++;
			}
		}
		if (cont ==2)
			System.out.println(n + " é primo");
		else
			System.out.println(n + " não é primo");
		sc.close();

	}

}
