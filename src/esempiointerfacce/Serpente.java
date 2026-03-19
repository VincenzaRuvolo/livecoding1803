package esempiointerfacce;

public class Serpente implements Corre, Striscia{

	@Override
	public void meotodoAstratto() {
		System.out.println("Metodo astratto di Corre implementato da Serpente");
		
	}

	@Override
	public void striscia() {
		System.out.println("Metodo astratto di Striscia implementato da Serpente");
		
		
	}

}
