package mibombitos;

import java.util.Scanner;

public class RepeteRepete {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int n, resultado;
		
		System.out.println("Informe um nemero pra tabuada fei");
		n = ler.nextInt();
		
		for(int i=0; i <= 10; i++) {
			resultado = n*i;
			System.out.println(n + "X" +i+ "=" + resultado);
			ler.close();
		}
		
	}
	
}
