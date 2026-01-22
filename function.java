package interfaces;

import java.util.function.Function;

public class function {
	
	public static void main(String[] args) {
		
		//Aceita um argumento e retorna uma resposta
		
		Function <Integer, String> parOuImpar = 
				numero -> numero % 2 == 0 ? "Par" : "Impar";
		System.out.println(parOuImpar.apply(55));
		
		//Composicao de funcao; tomar cuidado com a orden das variaveis nas funcoes
		Function<String, String> oResultadoE = 
				valor -> "O resultado é: " + valor;
				
	    String resultadoFinal = 
	    		parOuImpar.andThen(oResultadoE).apply(55);
	    
	    System.out.println(resultadoFinal);
	    
		
		
		
	}

}
