package one.gof.strategy;

public class StatusAcelerando implements Status {

	@Override
	public void acao() {
		System.out.println(" o carro está acelerando...");
		
	}
}
