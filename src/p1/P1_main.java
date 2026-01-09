package p1;

public class P1_main {
	
	public static void main(String[] args) {
		Betrag a = new Betrag(10, 45);
		System.out.println("a: " + a.getEuro() + " Euro " + a.getCent() + " Cent");
		
		Betrag b = new Betrag(1, 101);
		System.out.println("b: " + b.getEuro() + " Euro " + b.getCent() + " Cent");
		
		Betrag c = summe(a, b);
		System.out.println("Summe: " + c.getEuro() + " Euro " + c.getCent() + " Cent");
	}
	
	public static Betrag summe(Betrag a, Betrag b) {
		Betrag result = new Betrag(0, 0);
		result.setEuro(a.getEuro() + b.getEuro());
		result.setCent(a.getCent() + b.getCent());
		return result;
	}

}
