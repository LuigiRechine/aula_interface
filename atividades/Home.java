package aula_interface.atividades;

public class Home implements Computador{
	
	@Override
	public void ligar() {
		System.out.println("O computador home está ligado");
	}
	
	@Override
	public void reiniciar() {
		System.out.println("O computador home está reiniciando");
	}
	
	@Override
	public void desligar() {
		System.out.println("O computador home está desligado");
	}
	
	@Override
	public void carregandoSistema() {
		System.out.println("O computador home está carregando o sistema");
	}

}
