package AULA0104;

import java.util.Scanner;

public class ESTAÇÕES {
	public static void main(String[] args) {
		
	     Scanner leitor = new Scanner(System.in);
         System.out.print("Digite seu nome: ");
		 String nome = leitor.nextLine();

		 System.out.print("Digite o número do mês (1 a 12): ");
		 int numeroMes = leitor.nextInt();

		 String mes = "";
		 String estacao = "";

		 switch (numeroMes) {
		 case 1 ->  { mes = "Janeiro";   estacao = "Verão"; }
		 case 2 ->  { mes = "Fevereiro"; estacao = "Verão"; }
		 case 3 ->  { mes = "Março";     estacao = "Outono"; }
		 case 4 ->  { mes = "Abril";     estacao = "Outono"; }
		 case 5 ->  { mes = "Maio";      estacao = "Outono"; }
		 case 6 ->  { mes = "Junho";     estacao = "Inverno"; }
		 case 7 ->  { mes = "Julho";     estacao = "Inverno"; }
		 case 8 ->  { mes = "Agosto";    estacao = "Inverno"; }
		 case 9 ->  { mes = "Setembro";  estacao = "Primavera"; }
		 case 10 -> { mes = "Outubro";   estacao = "Primavera"; }
		 case 11 -> { mes = "Novembro";  estacao = "Primavera"; }
		 case 12 -> { mes = "Dezembro";  estacao = "Verão"; }
		 default -> {
		                System.out.println("Olá, " + nome + "! Você digitou um mês inválido.");
		                leitor.close();
		                return; 
		            }
		        }

		       
		        System.out.println("\nOlá, " + nome + "!");
		        System.out.println("O mês digitado foi " + mes + " e a estação é: " + estacao + ".");

		        leitor.close();
		    }
			
		
	}
