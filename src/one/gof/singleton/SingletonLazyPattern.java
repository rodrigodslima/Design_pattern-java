package one.gof.singleton;

public class SingletonLazyPattern {

	private static SingletonLazyPattern instancia;

	private SingletonLazyPattern() {
        System.out.println("Carregando configurações...");
    }

	public static SingletonLazyPattern getInstancia() {
		if (instancia == null) {
			instancia = new SingletonLazyPattern();
		}
		return instancia;
	}
}