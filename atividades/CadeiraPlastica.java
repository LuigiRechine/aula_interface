package aula_interface.atividades;

public class CadeiraPlastica implements Cadeira{
	
	@Override
	public void girar() {
		System.out.println("A cadera está girando");
	}
	
	@Override
	public void empilhar() {
		System.out.println("As cadeiras estão empilhadas");
	}
	
	@Override
	public void arrastar() {
		System.out.println("A cadeira está sendo arrastada");
	}
	
	@Override
	public void levantar() {
		System.out.println("Levantaram a cadeira");
	}

}
