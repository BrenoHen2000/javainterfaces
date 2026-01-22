package interfaces;

import java.util.List;
import java.util.Arrays;
import java.util.function.Supplier;

public class fornecedor {
	public static void main(String[] args) {
		
		Supplier<List<String>> umaLista = () 
				-> Arrays.asList("Bia", "joao", "gui");
		
		System.out.println(umaLista.get());	
	}

}
