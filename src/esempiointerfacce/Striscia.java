package esempiointerfacce;
//Modifica per GIT
public interface Striscia {
	
	public void striscia();
	
	public default void strisciaAlContrario() {
		System.out.println("Sta strisciando al contrario");
	}

}
