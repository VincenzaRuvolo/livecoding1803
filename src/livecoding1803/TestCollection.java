package livecoding1803;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Collection;

public class TestCollection {

	//Modifica per GIT
	public static void main(String[] args) {

		/*
		 * La Collection è un modo per raggruppare e gestire più oggetti, una sorta di
		 * contenitore Collection è l'interfaccia ArrayList è la classe concreta che
		 * implementa l'interfaccia LIST HashSet è la classe concreta che implemebta
		 * l'interfaccia SET
		 */
		// Non è possibile istanziare le iterfacce
		// Collection<String> collection00 = new Collection<>();

		Collection<String> collection = new ArrayList<>();
		// List è un'interfaccia
		List<String> collectionList = new ArrayList<>();

		// Di solito non si implementa con le classi concrete ma verso le interfacce
		ArrayList<String> collectionArrayList = new ArrayList<>();

		Collection<String> collectionSet = new HashSet<>();

		System.out.println("----------");
		System.out.println("----------");
		System.out.println("----------");

		// collection è una collezione quindi può diventare una LinkedList<>();
		collection = new LinkedList<>();

		// collectionList è una List quindi può diventare una LinkedList<>();
		collectionList = new LinkedList<>();

		// collection0 è un ArrayList quindi NON può diventare una LinkedList<>();
		// collectionArrayList = new LinkedList<>();

		// collection1 è una collezione quindi può diventare una LinkedList<>();
		collectionSet = new LinkedList<>();

		System.out.println("----------");
		System.out.println("----------");
		System.out.println("----------");

		// add() è il metodo che permette di aggiungere un elemento alla collezione
		// add(E elemento) -> E tipo generico (può essere String, Integer eccetera)
		// restiuisce true -> se l'elemento è stato aggiunto con successo
		// restiutisce false -> se l'elemento non è stato aggiunto
		collection.add("A");
		collection.add("B");
		collection.add("C");
		collection.add("D");
		collection.add("E");
		collection.add("F");

		collectionSet.add("1");
		collectionSet.add("2");

		collectionArrayList.add("A1");

		System.out.println("----------");
		System.out.println("----------");
		System.out.println("----------");

		stampa(collection);
		System.out.println("----------");
		stampa(collectionSet);
		System.out.println("----------");
		stampa(collectionArrayList);

		// stampa2 -> accetta solo ArrayList
		// stampa2(collection);
		System.out.println("----------");
		// stampa2(collectionSet);
		System.out.println("----------");
		stampa2(collectionArrayList);

		System.out.println("----------");
		System.out.println("----------");
		System.out.println("----------");

		/*
		 * Iterator it -> oggetto che permette di scorrere la collezione, elemento per
		 * elemento
		 * 
		 * hasNext() -> restituisce true se ci sono ancora elementi all'interno della
		 * collezione, funziona come un cursore
		 * 
		 * next() -> restituisce elemento e sposta il cursore più avanti
		 * 
		 * remove() -> rimuove in maniera thred-safe l'elemento corrente
		 */
		Iterator<String> it = collection.iterator();
		while (it.hasNext()) {
			String stringa = it.next();
			System.out.println(stringa);

			if (stringa.equals("D")) {
				it.remove();
			}

		}
		
		System.out.println("----------");

		stampa(collection);
		System.out.println("----------");
		
		System.out.println("----------");
		
		/*
		 * forEach -> stampare tutti gli elementi della collezione
		 * Per ogni elemento della lista esegui il System.out.println()
		 * i -> System.out.println(i) >>> lambda cioè una funzione anonima 
		 * i-> parametro della lambda
		 * System.out.println(i) -> corpo della lambda cioè cosa fa i, istruzioni
		 */
		collection.forEach(i -> System.out.println(i));
		System.out.println("----------");
		System.out.println("----------");
		System.out.println("----------");
		
		//forEachRemaining() -> stampa degli elementi, stampo tutto ciò che rimane dopo 
		//un eventuale utilizzo del metodo next()
		
		Iterator<String> it2 = collection.iterator();
		System.out.println("Valore: " + it2.next());
		System.out.println("Valore: " + it2.next());
		it2.forEachRemaining(i -> System.out.println(i));
		System.out.println("----------");

	}

	// Creo un metodo che stampa la Collection, quindi non ho bisogno di creare un
	// metodo
	// che stampa la LIST e uno che stampa il SET, creo un unico metodo che funziona
	// su
	// tutte le collezioni
	public static void stampa(Collection<String> c) {
		for (String s : c) {
			System.out.println(s);
		}
	}

	// stampa solo gli ArrayList
	public static void stampa2(ArrayList<String> c) {
		for (String s : c) {
			System.out.println(s);
		}
	}

}
