package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************");
		System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
		System.out.println("* Classe LPSA40 - Ler números e mostrar o maior (até  digitar negativo)...");
		
		Scanner sc = new Scanner(System.in);
		int numero, maior = Integer.MIN_VALUE;
		
		do {
			System.out.print("Digite um número (negativo para sair): ");
			numero = sc.nextInt();
			if (numero >= 0 && numero > maior)
{
				maior = numero;
			}
		} while (numero >= 0);
		
		if (maior == Integer.MIN_VALUE) {
			System.out.println("Nenhum número positivo foi digitado.");
		} else {
			System.out.println("Maior número positivo digitado: " + maior);
		}
		sc.close();

	}

}
