package aula_interface.atividades;

public class Ferrari implements Veiculo {

	@Override
	public void ligar() {
		System.out.println("A ferrari ligou");
	}

	@Override
	public void desligar() {
		System.out.println("A ferrari desligou");
	}

	@Override
	public void manobrar() {
		System.out.println("A ferrari está manobrando");
	}

	@Override
	public void engatar() {
		System.out.println("A ferrari está engatando");
	}

	@Override
	public void acelerar() {
		System.out.println("A ferrari acelerou");
	}

	@Override
	public void frear() {
		System.out.println("A ferrari freou");
	}

}
