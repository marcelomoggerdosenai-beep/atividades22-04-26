package mibombitos;

import java.util.Scanner;

public class Tuffozitos {
public static void main(String[] args) {
	
	Scanner ler = new Scanner (System.in);
	int força;
	String nome;
	System.out.println("informe o nome do neguinho:");
	nome = ler.next();
	
	System.out.println("informe o poder do caba veio:");
	força = ler.nextInt();
	
	if (força <= 20) {
		System.out.println("o "+nome+" é iniciante lil bro");
	} 
	else if (força <= 50) {
		System.out.println("o "+nome+" é Guerreiro do berrante");
	}
	else if (força <= 80) {
		System.out.println("o "+nome+" é Elite dos gamers");
	}
	else if (força <= 100) {
		System.out.println("o "+nome+" é Lengendario meu brotha");
	}
	else {
		System.out.println("Num deu não");
	}
}
	
}
