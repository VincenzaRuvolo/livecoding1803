package esempiointerfacce;

public interface Striscia {
	
	public void striscia();
	
	public default void strisciaAlContrario() {
		System.out.println("Sta strisciando al contrario");
	}

}
