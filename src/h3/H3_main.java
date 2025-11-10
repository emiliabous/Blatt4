package h3;

public class H3_main {
	public static void main(String[] args) {
		float celsiusFloat = 14.2f;
		float fahrenheitFloat = 2f;
		double celsiusDouble = 14.2;
		double fahrenheitDouble = 4;

		fahrenheitFloat = celsiusFloat * (9f / 5f) + 32;
		fahrenheitDouble = celsiusDouble * (9.0 / 5.0) + 32;

		System.out.println("celsiusFloat hat den Wert " + celsiusFloat);
		System.out.println("fahrenheitFloat hat den Wert " + fahrenheitFloat);
		System.out.println("celsiusDouble hat den Wert " + celsiusDouble);
		System.out.println("fahrenheitDouble hat den Wert " + fahrenheitDouble);
	}
}
