package esempiointerfacce;

public class Main {

	
	public static void main(String[] args) {
		
		//NON è possibile istanziare un'interfaccia
		//Corre interfacciaCorre = new Corre();
		
		
		Persona p1 = new Persona();
		p1.meotodoAstratto();
		p1.metodoCorre();
		
		Serpente s1 = new Serpente();
		s1.meotodoAstratto();
		s1.metodoCorre();
		s1.strisciaAlContrario();
		
		//Polimorfismo
		Corre interCorreS = new Serpente();
		interCorreS.meotodoAstratto();
		interCorreS.metodoCorre();
		
		
	}
}
