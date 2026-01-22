package interfaces;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;

public class biFunctions {
public static void main(String[] args) {
	//aceita duas variaveis e retorna um resultado	
	BiFunction<Double, Double, String> resultado = (x,y) 
			-> { double notaFinal = (x + y) /2;
			return notaFinal >= 7 ? "Aprovado" : "Reprovado";
			};
	
			System.out.println(resultado.apply(9.5,5.4));
			
	System.out.println("-----------------------------------------");
	
	//BinaryOperator é uma especificacao do biFunctions 
	BinaryOperator<Double> Media =
			(n1,n2) -> (n1+n2)/2;
			System.out.println(Media.apply(9.5,5.4));
}
}