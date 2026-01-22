package interfaces;

import java.util.ArrayList;
import java.util.function.Consumer;

public class consumer {
	//aceita uma variavel e nao retorna resultado
	
	public static void main(String[] args) {
		
		ArrayList<String> lista = new ArrayList<String>();
		lista.add("Joao");
		lista.add("diego");		
		
		Consumer<String> ImprimeLista = (nome) 
				-> System.out.println("Usuario : " + nome);
				
		lista.forEach(ImprimeLista);
	}

}
