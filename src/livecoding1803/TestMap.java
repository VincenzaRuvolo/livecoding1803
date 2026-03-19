package livecoding1803;

import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
//Modifica per GIT
public class TestMap {

	public static void main(String[] args) {

		/*
		 * Mappe: serie di coppie, insieme di coppie, due elementi distinti Key -> K,
		 * chiave, ed è unica, non ci possono essere valori duplicati Value -> V, valore
		 * Map<K, V> Map<Chiave, Valore>
		 * 
		 * Map -> l'interfaccia che rappresenta la struttura Key Value il primo tipo
		 * String si riferisce al tipo di dato per la chiave il secondo tipo String si
		 * rigferisce al tipo di dato per il valore HashMap è la classe, è
		 * l'implementazione più utilizzata, non ordinata
		 */

		Map<String, String> mappa = new HashMap<>();

		// put() -> inserisce gli elementi oppure aggiorna il valore
		mappa.put("AE0", "Alfa Romeo");
		mappa.put("UI0", "Fiat Panda");
		mappa.put("UM9", "Fiat 500");
		mappa.put("LOI", "Audi TT");
		mappa.put("RE3", "Classe A");

		// keySet() -> per recuperare solo le chiavi
		for (String key : mappa.keySet()) {
			System.out.println(key);
		}
		System.out.println("----------");
		Set<String> chiavi = mappa.keySet();

		System.out.println("----------");

		// values() -> per recuperare solo i valori
		for (String valori : mappa.values()) {
			System.out.println(valori);
		}
		System.out.println("----------");
		System.out.println("----------");

		// riconosce che è già presente la chiave LOI, il primo parametro
		// allora sostituisce il valore con quello passato come secondo parametro
		mappa.put("LOI", "Ferrari Enzo");

		// remove() -> serve per rimuove un elemento in base alla chiave
		mappa.remove("RE3");

		/*
		 * Iterare sulle mappe in modo diretto non è possibile Map.Entry serve per
		 * scorrere le chiavi e i valori mappa.entrySet() è un metodo che restituisce un
		 * Insieme, un set di oggetti Map.Entry, ognuno di questi oggetti rappresenta la
		 * coppia chiave-valore
		 */
		for (Map.Entry<String, String> m : mappa.entrySet()) {
			// getKey()-> restituisce la chiave
			// getValue() -> restituisce il valore
			System.out.println(m.getKey() + " " + m.getValue());
		}

		System.out.println("----------");
		System.out.println("----------");

		// get() -> restituisce un valore in base alla chiave
		System.out.println(mappa.get("AE0"));
		System.out.println("----------");
		// containsKey(chiave) -> controlla se la chiave è presente nella mappa
		System.out.println(mappa.containsKey("LOI"));
		System.out.println(mappa.containsKey("POIU"));
		System.out.println("----------");
		// containsValue(valore) -> controlla se un valore è presente nella mappa
		System.out.println(mappa.containsValue("Alfa Romeo"));
		System.out.println(mappa.containsValue("Alfa"));
		System.out.println("----------");
		System.out.println("----------");

		// size() -> ritorna il numero di elementi presenti nella mappa
		System.out.println(mappa.size());
		System.out.println("----------");
		// isEmpty() -> controlla se la mappa è vuota
		System.out.println(mappa.isEmpty());
		System.out.println("----------");
		System.out.println("----------");

		// clear() -> svuota la mappa
		mappa.clear();
		System.out.println(mappa.isEmpty());
		System.out.println(mappa.size());

		// SortedMap ha un ordinamento, ordinamento crescente
		//viene applicato solo alle chiavi, NON ai valori
		SortedMap<String, String> persone = new TreeMap<>();

		persone.put("CD89", "Carmen Blu");
		persone.put("GE12", "Elia Neri");
		persone.put("AB12", "Paola Verde");
		persone.put("BC56", "Giovanna Neri");
		
		System.out.println(persone);

	}
}
