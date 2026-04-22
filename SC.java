package mibombitos;

import java.util.Scanner;

public class SC {
public static void main(String[] args) {
	int mes;
	Double nome;
	Scanner ler = new Scanner(System.in);
	System.out.println("informe o nome do usuario: ");
	nome = ler.nextDouble();
	
	System.out.println("Informe um mês de 1 a 12:");
	
	mes = ler.nextInt();
	
	switch (mes) {
	case 1:
		System.out.println("O mês é Janeiro e é Verão "+nome);
	case 2:
		System.out.println("O mês é Fevereiro e é Verão "+nome);
	case 3:
		System.out.println("O mês é Março e é Outono "+nome);
	case 4:
		System.out.println("O mês é Abril e é Outono "+nome);
	case 5:
		System.out.println("O mês é Maio e é Outono "+nome);
	case 6:
		System.out.println("O mês é Junho e é Inverno "+nome);
	case 7:
		System.out.println("O mês é Julho e é Inverno "+nome);
	case 8:
		System.out.println("O mês é Agosto e é Inverno "+nome);
	case 9:
		System.out.println("O mês é Setembro e é Primavera "+nome);
	case 10:
		System.out.println("O mês é Outubro e é Primvera "+nome);
	case 11:
		System.out.println("O mês é Novembro e é Primaveira "+nome);
	case 12:
		System.out.println("O mês é Dezembro e é Verão "+nome);
		break;
		default:
			System.out.println("O mês não é valido!");
			ler.close();
	}
	
	
}
	
	
}
