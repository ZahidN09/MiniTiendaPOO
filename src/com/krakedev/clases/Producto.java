package com.krakedev.clases;

public class Producto {
	private String nombre;
	private double precio;
	private int stock;
	
	public Producto(String nombre,double precio,int stock) {
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
	}
	
	public double calcularPrecioConDescuento(double porcentaje) {
		if(porcentaje < 0 || porcentaje > 100) {
			return this.precio;
		}
		return this.precio - (this.precio*porcentaje)/100;
	}
	
	public boolean hayStock(int cantidad) {
		if(cantidad > 0 && cantidad <= this.stock) {
			return true;
		}
		return false;
	}
	
	public String getNombre() {
		return nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
}
