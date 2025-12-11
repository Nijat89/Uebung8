package h1;

public class H1_main {
	public static void main(String[] args) {

		System.out.println("---1. Erstellung und Kürzung---");
		Bruch b1 = new Bruch(96, 27);
		System.out.println("Bruch b1 Original: " + b1);

		b1.shorten();
		System.out.println("Bruch b1 nach Kürzung: " + b1);

		System.out.println("\n---2. Prüfung auf gleichen Wert--- \n ");
		Bruch b2 = new Bruch(10, 15);
		Bruch b3 = new Bruch(2, 3);
		Bruch b4 = new Bruch(5, 7);

		System.out.println("Bruch b2: " + b2 + " & Bruch b3: " + b3);

		System.out.println("Hat b2 denselben Wert wie b3? " + b2.hasSameValueAs(b3));

		System.out.println("\nBruch b2: " + b2 + " & Bruch b4: " + b4);

		System.out.println("Hat b2 denselben Wert wie b4? " + b2.hasSameValueAs(b4));
	}

}