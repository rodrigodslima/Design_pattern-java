package one.gof.strategy;

public class StatusDesligando implements Status {

	@Override
	public void acao() {
		System.out.println(" o carro está desligando... ");
		
	}
}