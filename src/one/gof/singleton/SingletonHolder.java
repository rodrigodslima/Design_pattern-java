package one.gof.singleton;

// Singleton com Holder Pattern

public class SingletonHolder {
	
    private SingletonHolder() {
        System.out.println("Conexão com API iniciada");
    }

    private static class Holder {
        private static final SingletonHolder INSTANCIA = new SingletonHolder();
    }

    public static SingletonHolder getInstancia() {
        return Holder.INSTANCIA;
    }
}