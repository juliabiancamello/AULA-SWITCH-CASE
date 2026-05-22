package AULA0104;

import java.util.Scanner;

public class SIGNO {
	public static void main(String[] args) {
         Scanner leitor = new Scanner(System.in);

         System.out.print("Digite o dia de nascimento: ");
		 int dia = leitor.nextInt();

		 System.out.print("Digite o mês de nascimento (1 a 12): ");
		 int mes = leitor.nextInt();

		 String signo = "";

		 if (mes == 1) {
		      signo = (dia <= 19) ? "Capricórnio" : "Aquário";
		 } else if (mes == 2) {
		      signo = (dia <= 18) ? "Aquário" : "Peixes";
		 } else if (mes == 3) {
		      signo = (dia <= 20) ? "Peixes" : "Áries";
		 } else if (mes == 4) {
		      signo = (dia <= 19) ? "Áries" : "Touro";
		 } else if (mes == 5) {
		      signo = (dia <= 20) ? "Touro" : "Gêmeos";
		 } else if (mes == 6) {
		      signo = (dia <= 20) ? "Gêmeos" : "Câncer";
		 } else if (mes == 7) {
		      signo = (dia <= 22) ? "Câncer" : "Leão";
		 } else if (mes == 8) {
		      signo = (dia <= 22) ? "Leão" : "Virgem";
		 } else if (mes == 9) {
		      signo = (dia <= 22) ? "Virgem" : "Libra (Fora da lista fornecida)";
		 } else if (mes == 12) {
		      signo = (dia <= 21) ? "Sagitário (Fora da lista fornecida)" : "Capricórnio";
		 } else {
		      signo = "Mês não listado nas regras";
		 }

		     
		        System.out.println("\nSigno correspondente: " + signo);

		        leitor.close();
		    }

	}

