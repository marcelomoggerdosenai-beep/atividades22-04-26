package mibombitos;

import java.util.Scanner;

public class tuffão {
public static void main(String[] args) {
	Scanner ler = new Scanner(System.in);
	double a;
	System.out.println("infrome um valor: ");
	a = ler.nextDouble();
	ler.close();
	System.out.println(a %5 == 0 ? "o numero "+a+" é multiplo de 5 " : "o numero não é multiplo de 5");
}
}
