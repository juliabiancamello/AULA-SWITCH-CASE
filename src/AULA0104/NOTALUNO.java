package AULA0104;

import java.util.Scanner;

public class NOTALUNO {
	public static void main(String[] args) {
		double nota1;
		double nota2;
		double nota3;
		double nota4;
		double media = 21;
		
		Scanner ler = new Scanner (System.in);
		
		System.out.println("Informe a primeira nota: ");
		nota1 = ler.nextDouble();
		
		System.out.println("Informe a segunda nota: ");
		nota2 = ler.nextDouble();
		
		System.out.println("Informe a terceira nota: ");
		nota3 = ler.nextDouble();
		
		System.out.println("Informe a quarta nota: ");
		nota4 = ler.nextDouble();
		
		ler.close();
		media =((nota1+nota2+nota3+nota4)/4);
		String mensagem = media >= 7 ? "Aprovado" : "Reprovado";
		System.out.println(mensagem);
		
	}

}
