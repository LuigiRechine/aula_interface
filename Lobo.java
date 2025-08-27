package aula_interface;

public class Lobo implements Animal{
	
	@Override
	public void dormir() {
		System.out.println("O Lobinho está dormindo");
	}
	
	@Override
	public void caminhar() {
		System.out.println("Lobo caminhando");
	}
	
	@Override
	public void correr() {
		System.out.println("Lobo correndo");
	}
	
	@Override
	public void emitirSom() {
		System.out.println("Lobo está uivando");
	}

}
