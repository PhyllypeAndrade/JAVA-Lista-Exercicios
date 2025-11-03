package LuizPhyllypeDaSilvaAndrade;

import java.util.Scanner;

public class LPSA01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        System.out.println("**************************");
        System.out.println("* Aluno: Luiz Phyllype - RA 0023760");
        System.out.println("* Classe LPSA01 - Número positivo ou negativo...");
        
           Scanner sc = new Scanner(System.in);
           System.out.print("Digite um número: ");
           int num = sc.nextInt();
           if (num > 0)
        	   System.out.println("Positivo");
           else
        	   System.out.println("Negativo");
           sc.close();
	}
}
