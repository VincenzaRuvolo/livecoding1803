package livecoding1803;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;

public class TestList {

	public static void main(String[] args) {

		/*
		 * Le liste sono collezioni ordinate di elementi, sono ammessi duplicati la
		 * sequenze in cui sono aggiunti gli elementi definisce l'ordine
		 * 
		 * List -> è l'interfaccia <String> -> è il tipo generico, la lista conterrà
		 * solo stringhe, solo String nomi -> è l'identificatore della lista = new
		 * ArrayList<>(); -> è la classe concreta che implemnta List
		 */

		// Creo un array dinamico, una lista memorizzata
		List<String> nomi = new ArrayList<>();

		// add() -> aggiunge un elemento
		nomi.add("Renato");
		nomi.add("Dario");
		nomi.add("Antonino");
		nomi.add("Anna");
		nomi.add("Paola");
		nomi.add("Carmen");
		nomi.add("Antonino");
		nomi.add("Anna");

		// get() -> recupera un elemento specificando l'indice
		System.out.println(nomi.get(0));
		System.out.println(nomi.get(3));
		System.out.println(nomi.get(5));

		System.out.println("------------");
		// set() -> aggiornare un elemento specificando l'indice
		nomi.set(3, "Amedeo");
		System.out.println(nomi.get(3));

		System.out.println("------------");

		//stampa tutti gli elementi tramite un ciclo for
		for (String s : nomi) {
			System.out.println(s);
		}
		// remove() -> per rimuovere un elemento specificando l'indice
		nomi.remove(4);

		System.out.println("------------");

		/*
		 * forEach() -> permette di iterare sugli elementi di una collezione
		 * è un metodo più compatto e conciso rispeto al ciclo for scritto sopra
		 * prende un parametro Consumer
		 * LAMBDA -> funzione anonima, blocco di codice anonimo
		 * lambda expression -> n -> System.out.println(n)
		 * lista di parametri -> istruzioni
		 * 
		 * n -> l'elemento corrente della lista
		 * System.out.println(n) -> l'azione da eseguire
		 */
		nomi.forEach(n -> System.out.println(n));
		System.out.println("------------");
		//size() -> restituisce il numero di elementi presenti nella lista
		int numeroElementi = nomi.size();
		System.out.println(numeroElementi);

		System.out.println("------------");
		System.out.println("------------");
		
		//Implementando con LinkedList al posto di List ho accesso a tutti i metodi 
		//di List e di LinkedList, MA è poco flessibile
		LinkedList<String> lettere = new LinkedList<>();
		
		lettere.add("A");
		
		//addFirst() -> aggiungere un elemento all'inzio della lista
		lettere.addFirst("B");
		
		System.out.println(lettere.get(0));
		//getLast() -> restituisce l'ultimo elemento della lista
		System.out.println(lettere.getLast());
		
	}

}
