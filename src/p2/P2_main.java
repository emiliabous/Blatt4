package p2;

public class P2_main {
	public static void main(String[] args) {
		int a = 3;
		int b = 5;
		int c = 6;
		double x = 1.5;
		double y = 2.3;
		int intResult1 = 1;
		double doubleResult1 = 2;
		int intResult2 = 1;
		double doubleResult2 = 2;
		int intResult3 = 1;
		double doubleResult3 = 2;

		intResult1 = c - a * 3;
		intResult2 = c / b;
		intResult3 = a + b / c;

		doubleResult1 = c / b;
		doubleResult2 = c + a / b;
		doubleResult3 = x + y * b;

		System.out.println("intResult1 hat den Wert " + intResult1);
		System.out.println("doubleResult1 hat den Wert " + doubleResult1);
		System.out.println("intResult2 hat den Wert " + intResult2);
		System.out.println("doubleResult2 hat den Wert " + doubleResult2);
		System.out.println("intResult3 hat den Wert " + intResult3);
		System.out.println("doubleResult3 hat den Wert " + doubleResult3);
	}
}
