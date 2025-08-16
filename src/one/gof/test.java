package one.gof;

import one.gof.facade.Facade;
import one.gof.singleton.SingletonAnticipated;
import one.gof.singleton.SingletonEnumServEmail;
import one.gof.singleton.SingletonHolder;
import one.gof.singleton.SingletonLazyPattern;
import one.gof.strategy.Carro;
import one.gof.strategy.Status;
import one.gof.strategy.StatusAcelerando;
import one.gof.strategy.StatusDesligando;
import one.gof.strategy.StatusFreando;

public class test {

	public static void main(String[] args) {
		
		// Singleton
		
		
		System.out.println("=== Singleton ===");System.out.println();
		System.out.println("=== LazyPattern ===");
		SingletonLazyPattern c1 = SingletonLazyPattern.getInstancia();
		SingletonLazyPattern c2 = SingletonLazyPattern.getInstancia();
        System.out.println("Mesma instância? " + (c1 == c2));

        System.out.println("\n=== Singleton com inicialização antecipada ===");
		SingletonAnticipated bd1 = SingletonAnticipated.getInstancia();
		SingletonAnticipated bd2 = SingletonAnticipated.getInstancia();
	    System.out.println("Mesma instância? " + (bd1 == bd2));
	    
	    System.out.println("\n=== Singleton com Holder Pattern ===");
	    SingletonHolder api1 = SingletonHolder.getInstancia();
	    SingletonHolder api2 = SingletonHolder.getInstancia();
        System.out.println("Mesma instância? " + (api1 == api2));
        
        System.out.println("\n=== Singleton com Enum ===");
        SingletonEnumServEmail.INSTANCIA.enviarEmail("teste@email.com", "Olá mundo!");
        System.out.println();
        
        // Strategy
        
        System.out.println("=== Strategy ===");
        Status Acelerando = new StatusAcelerando();
        Status Freando = new StatusFreando();
        Status Desligando = new StatusDesligando();
        
        Carro carro = new Carro();
        
        carro.setStatus(Acelerando);
        carro.acao();
        carro.acao();
        carro.acao();
        carro.setStatus(Freando);
        carro.acao();
        carro.acao();
        carro.setStatus(Desligando);
        carro.acao();
        System.out.println();
        
        // Facade
        
        System.out.println("=== Facade ===");
        Facade facade = new Facade();
		facade.migrarCliente("João", "123456789");
        
	}
}
