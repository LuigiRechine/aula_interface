package aula_interface.atividades;

public class ObjetosCadeira {

	public static void main(String[] args) {
		
		Cadeira objetocadeira1 = new CadeiraPlastica();
		Cadeira objetocadeira2 = new CadeiraPlastica();
		
		System.out.println("----------CADEIRA 1----------");
		objetocadeira1.girar();
		objetocadeira1.levantar();
		
		System.out.println("----------CADEIRA 2----------");
		objetocadeira2.empilhar();
		objetocadeira2.arrastar();

	}

}