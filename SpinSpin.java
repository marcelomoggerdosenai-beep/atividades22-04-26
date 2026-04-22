package mibombitos;

public class SpinSpin {
	public static void main(String[] args) {
		int c;
		int a = 0;
		int b = 1;
System.out.println(0);
		for (int i = 2; i <= 10; i++) {
			c = a + b;
			System.out.println(c);

			a = b;
			b = c;
		}

	}
}