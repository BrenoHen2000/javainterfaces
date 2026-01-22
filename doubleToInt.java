package interfaces;

import java.util.function.DoubleToIntFunction;
import java.util.function.DoubleToLongFunction;

public class doubleToInt {
	public static void main(String[] args) {
		DoubleToIntFunction toInt = (a) -> (int) a;
		
		DoubleToLongFunction toLong = (b) -> (long) b;
		
		System.out.println(toInt.applyAsInt(45.24566));
		System.out.println(toLong.applyAsLong(1445.26456));
	}

}
