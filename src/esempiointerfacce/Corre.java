package esempiointerfacce;

//interfacce aggiunge costanti, metodi, funzionalità 
//NON può contenere costruttori, variabili statiche, varibili d'istanza
public interface Corre {
	
	public default void metodoCorre() {
		System.out.println("Sta correndo...");
	}

	public void meotodoAstratto();
}
