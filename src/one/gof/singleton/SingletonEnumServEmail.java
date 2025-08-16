package one.gof.singleton;

//Singleton com Enum (forma recomendada pela Oracle)

public enum SingletonEnumServEmail {
	
	INSTANCIA;

	public void enviarEmail(String destino, String mensagem) {
		System.out.println("Enviando email para " + destino + ": " + mensagem);
	}
}
