package h2;

public class H2_main {
	public static void main(String[] args) {
		boolean x = true;
		boolean y = true;
		boolean a = true;
		boolean b = true;
		boolean c = true;
		int input = 11;

		if (input == 10 || input == 11) {
			x = true;
		} else
			x = false;
		if (input == 11 || input == 1) {
			y = true;
		} else
			y = false;

		if (x == true && y == true) {
			a = true;
		} else
			a = false;

		if (x == true || x ^ y) {
			b = true;
		} else
			b = false;

		if ((x == true && y == false) || (x == false && y == false)) {
			c = true;
		} else
			c = false;

		System.out.println("input hat den Wert " + input);
		System.out.println("x hat den Wert " + x);
		System.out.println("y hat den Wert " + y);
		System.out.println("a hat den Wert " + a);
		System.out.println("b hat den Wert " + b);
		System.out.println("c hat den Wert " + c);
	}
}
