package com.krakedev.clases;

public class Direccion {
	
	private String callePrincipal;
	private String numero;
	
	public Direccion(String callePrincipal,String numero) {
		this.callePrincipal = callePrincipal;
		this.numero = numero;
	}
	
	public String getCallePrincipal() {
		return callePrincipal;
	}
	public String getNumero() {
		return numero;
	}

}
