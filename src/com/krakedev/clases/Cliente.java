package com.krakedev.clases;

public class Cliente {
	private String nombre;
	private Direccion direccion;
	
	public Cliente(String nombre,String callePrincipal,String numero) {
		this.nombre = nombre;
		this.direccion = new Direccion(callePrincipal,numero);
	}
	
	public void mostarDatos() {
		System.out.println("******** CLIENTE: " + this.nombre + " ********");
		System.out.println("Dirección: " + this.direccion.getCallePrincipal());
		//System.out.println("Número Calle: " + this.direccion.getNumero());
	}
}
