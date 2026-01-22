package interfaces;

import java.util.function.Predicate;

public class predicadoComposicao {
	public static void main(String[] args) {
		
		Predicate<Integer> isPar = num 
				-> num%2 == 0;
		Predicate<Integer> isTresDigitos = num 
				-> num >= 100 && num <= 999;
				
		System.out.println(isPar.and(isTresDigitos).test(123));
		System.out.println(isPar.or(isTresDigitos).test(60));
		System.out.println(isPar.test(5));

	}

}
