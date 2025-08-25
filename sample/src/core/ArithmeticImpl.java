package core;

public class ArithmeticImpl {
	public static void main(String[] args) {
		Arithmetic ath = (x, y) -> {
			System.out.println("result ");
			return x+y;
		};
		
		int a = ath.add(10, 5);
		System.out.println(a);
		ath.display();
		Arithmetic.message();
	}
}
