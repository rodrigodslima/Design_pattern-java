package one.gof.singleton;

//Singleton com inicialização antecipada (Eager Initialization)

public class SingletonAnticipated {
	
	private static final SingletonAnticipated instancia = new SingletonAnticipated ();

    private SingletonAnticipated() {
        System.out.println("Conexão criada");
    }

    public static SingletonAnticipated getInstancia() {
        return instancia;
    }
}
 