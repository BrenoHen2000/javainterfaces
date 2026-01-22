package interfaces;

import java.util.function.BiPredicate;

public class bipredicate {
	// é um predicado de 2 valores
	
	public static void main(String[] args) {
		BiPredicate<Integer, Integer> Isbigger = (a,b) -> a>b;
		
		System.out.println(Isbigger.test(4, 5));
	}

}
