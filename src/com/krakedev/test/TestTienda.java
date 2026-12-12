package com.krakedev.test;

import com.krakedev.clases.Cliente;
import com.krakedev.clases.Producto;

public class TestTienda {

	public static void main(String[] args) {
		// Test 1
		Cliente cl1 = new Cliente("Ana","Av.Central","123");
		
		cl1.mostarDatos();
		
		// Test 2
		Producto p1 = new Producto("Celular",20.0,8);
		double precioFinal = p1.calcularPrecioConDescuento(10.0);
		System.out.println("******** Producto: " + p1.getNombre() + "********");
		System.out.println("Precio con Descuento: " + precioFinal);
		System.out.println("Precio Original: " + p1.getPrecio());
		
		boolean hay2Productos = p1.hayStock(2);
		boolean hay10Productos = p1.hayStock(10);
		System.out.println("Hay 2 en stock?: " + hay2Productos);
		System.out.println("Hay 10 en stock?: " + hay10Productos);

		precioFinal = p1.calcularPrecioConDescuento(120.0);
		System.out.println("Precio con Descuento inválido: " + precioFinal);
		System.out.println("Precio Original: " + p1.getPrecio());

		
	}

}
