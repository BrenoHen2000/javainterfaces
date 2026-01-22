package interfaces;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class biConsumer {
	public static void main(String[] args) {
	//aceita duas variaveis e nao retorna resultado
		Map<String, Integer> usuarioNota = new HashMap<String, Integer>();
		usuarioNota.put("Roberto", 40);
		usuarioNota.put("Joao", 50);
		usuarioNota.put("DAvid", 60);
		usuarioNota.put("Lucas", 80);

		
		//muito usado para imprimir itens de um Map
		BiConsumer<String, Integer> imprimirMapa = (nome, nota) 
				-> System.out.println("Canditado: " + nome + " média: " + nota);
				
				
		usuarioNota.forEach(imprimirMapa);
	}

}
