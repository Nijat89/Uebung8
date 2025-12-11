package h1;

public class Bruch {
	public int zaehler;
	public int nenner;

	public Bruch(int zaehler, int nenner) {
		this.zaehler = zaehler;
		this.nenner = nenner;

	}

	private int ggT(int x, int y) {

		x = Math.abs(x);
		y = Math.abs(y);

		while (y != 0) {
			int r = x % y;
			x = y;
			y = r;
		}
		return x;

	}

	public void shorten() {

		int teiler = ggT(this.zaehler, this.nenner);

		this.zaehler = this.zaehler / teiler;
		this.nenner = this.nenner / teiler;
	}

	public boolean hasSameValueAs(Bruch b) {
		int kreuzprodukt1 = this.zaehler * b.nenner;
		int kreuzprodukt2 = b.zaehler * this.nenner;

		return kreuzprodukt1 == kreuzprodukt2;

	}

	public String toString() {
		return this.zaehler + "/" + this.nenner;
	}

}
