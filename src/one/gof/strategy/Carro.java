package one.gof.strategy;

public class Carro {
	
	private Status status;
	
	public void setStatus(Status status) {
		this.status = status;
	}
	
	public void acao() {
		status.acao();
	}

}
