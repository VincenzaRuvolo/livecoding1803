package livecoding1803;

import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;

public class TestSet {

	public static void main(String[] args) {

		/*
		 * SET -> insieme Collezione non ordinata di elementi, in cui non sono ammessi
		 * duplicati
		 * 
		 * Set -> l'interfaccia
		 * HashSet -> è la classe concreta che implementa l'interfaccia Set
		 * 
		 * Se implemento con Set ho accesso SOLO ai metodi di Set, così è più
		 * flessibile il codice, è più generico, è una buona pratica
		 */

		Set<String> scrivania = new HashSet<>();
		
		//metodo add()
		scrivania.add("Computer");
		scrivania.add("Mouse");
		scrivania.add("Quaderno");
		scrivania.add("Penna");
		scrivania.add("Cuffie");
		
		//questi elementi non vengono aggiunti, non sono ammessi duplicati
		scrivania.add("Quaderno");
		scrivania.add("Quaderno");
		
		for (String s : scrivania) {
			System.out.println(s);
		}
		
		System.out.println("----------");
		
		//TreeSet è una classe concreta che implementa SortedSet che estende Set
		//non sono ammessi duplicati MA l'ordinamento è naturale
		TreeSet<String> scrivaniaOrdinata = new TreeSet<>();
		
		scrivaniaOrdinata.add("Matita");
		scrivaniaOrdinata.add("Gomma");
		scrivaniaOrdinata.add("Telefono");
		scrivaniaOrdinata.add("Mouse");
		scrivaniaOrdinata.add("Cuffie");
		
		for (String s : scrivaniaOrdinata) {
			System.out.println(s);
		}
		System.out.println("----------");
		System.out.println("----------");
		
		/*
		 * Il metodo addAll() aggiunge tutti gli elementi di un HashSet a un TreeSet
		 * ottenendo così un SET ordinato secondo l'ordine alfabetico
		 * restituisce un booleano, true se almeno uno degli elementi è stato
		 * aggiunto, false se tutti gli elementi sono già presenti 
		 */
		scrivaniaOrdinata.addAll(scrivania);
		
		for (String s : scrivaniaOrdinata) {
			System.out.println(s);
		}
	}

}
