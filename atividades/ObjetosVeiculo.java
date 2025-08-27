package aula_interface.atividades;

public class ObjetosVeiculo {

	public static void main(String[] args) {
		
		Ferrari objetoFerrari1 = new Ferrari();
		Ferrari objetoFerrari2 = new Ferrari();
		
		System.out.println("----------FERRARI 1----------");
		objetoFerrari1.ligar();
		objetoFerrari1.frear();
		objetoFerrari1.manobrar();
		objetoFerrari1.desligar();
		
		System.out.println("----------FERRARI 1----------");
		objetoFerrari2.ligar();
		objetoFerrari2.acelerar();
		objetoFerrari2.frear();
		objetoFerrari2.engatar();

	}

}
