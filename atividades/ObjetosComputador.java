package aula_interface.atividades;

public class ObjetosComputador {

	public static void main(String[] args) {
		
		Computador objetoGamer1 = new Gamer();
		Computador objetoGamer2 = new Gamer();
		Computador objetoGamer3 = new Gamer(); 
		
		Computador objetoHome1 = new Home();
		Computador objetoHome2 = new Home();
		Computador objetoHome3 = new Home(); 
		
		System.out.println("----------GAMER 1----------");
		objetoGamer1.ligar();
		objetoGamer1.carregandoSistema();
		
		System.out.println("----------GAMER 2----------");
		objetoGamer2.reiniciar();
		objetoGamer2.desligar();
		
		System.out.println("----------GAMER 3----------");
		objetoGamer3.carregandoSistema();
		objetoGamer3.desligar();
		
		System.out.println("----------HOME 1----------");
		objetoHome1.ligar();
		objetoHome1.carregandoSistema();
		
		System.out.println("----------HOME 2----------");
		objetoHome2.reiniciar();
		objetoHome2.desligar();
		
		System.out.println("----------HOME 3----------");
		objetoHome3.carregandoSistema();
		objetoHome3.desligar();

	}

}