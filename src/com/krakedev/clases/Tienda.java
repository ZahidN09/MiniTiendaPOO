package com.krakedev.clases;

public class Tienda {
	private double totalVendido;

	public Tienda() {
		this.totalVendido = 0.0;
	}

	public boolean vender(Cliente cliente, Producto producto, int cantidad) {
		if (cantidad <= 0)return false;
		if (!producto.hayStock(cantidad))return false;

		producto.setStock(producto.getStock() - cantidad);
		totalVendido += producto.getPrecio()*cantidad;
		return true;

	}

	public double consultarTotalVendido() {
		return totalVendido;
	}
}
