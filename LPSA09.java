package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA09 - Ordem crescente (três números)...");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Digite três números: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int menor, meio, maior;
			if (a <= b && a <= c) {
				menor = a;
				if (b <= c) {
					meio = b; maior = c;
				} else {
					meio = c; maior = b;
				}
			} else if (b <= a && b <= c) {
				menor = b;
				if (a <= c) {
					meio = a; maior = c;
				} else {
					meio = c; maior = a;
				}
			} else {
                  menor = c;
                  if (a <= b) {
                	  meio = a; maior = b;
                  } else {
                	  meio = b; maior = a;
                  }
	}
		System.out.println("Ordem crescente: " + menor + "," + meio +", " + maior);
		sc.close();

}
}