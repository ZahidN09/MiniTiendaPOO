package com.krakedev.test;

import com.krakedev.clases.Cliente;
import com.krakedev.clases.Producto;
import com.krakedev.clases.Tienda;

public class TestTienda {

	public static void main(String[] args) {
		// Paso 1
		System.out.println("****************Test 1****************");
		Cliente ana = new Cliente("Ana", "Av.Central", "123");

		ana.mostarDatos();

		// Paso 2
		System.out.println("****************Test 2****************");
		Producto teclado = new Producto("Teclado", 20.0, 8);
		Producto mouse = new Producto("Mouse", 10.0, 4);
		System.out.println("Producto: " + teclado.getNombre() +" ; Precio: " + teclado.getPrecio() + " ; Stock: " + teclado.getStock());
		System.out.println("Producto: " + mouse.getNombre() +" ; Precio: " + mouse.getPrecio() + " ; Stock: " + mouse.getStock());
		

		// Paso 3
		System.out.println("****************Test 3****************");
		double descuento = 10.0;
		double precioDescuento = teclado.calcularPrecioConDescuento(descuento);
		System.out.println("******** Producto: " + teclado.getNombre() + "********");
		System.out.println("Precio con " + descuento + "% de descuento: " + precioDescuento);
		System.out.println("Precio Original: " + teclado.getPrecio());

		// Paso 4
		System.out.println("****************Test 4****************");
		Tienda tienda = new Tienda();
		boolean venta1 = tienda.vender(ana, teclado, 2);
		System.out.println("******Venta 1*******");
		System.out.println("Estado: " + venta1);
		System.out.println("Stock de teclado: " + teclado.getStock());
		System.out.println("Total de ventas de la tienda: " + tienda.consultarTotalVendido());

		// Paso 5
		System.out.println("****************Test 5****************");
		boolean venta2 = tienda.vender(ana, teclado, 10);
		System.out.println("******Venta 2*******");
		System.out.println("Estado: " + venta2);
		System.out.println("Stock de teclado: " + teclado.getStock());
		System.out.println("Total de ventas de la tienda: " + tienda.consultarTotalVendido());

		// Paso 6
		System.out.println("****************Test 6****************");
		boolean venta3 = tienda.vender(ana, mouse, 1);
		System.out.println("******Venta 3*******");
		System.out.println("Estado: " + venta3);
		System.out.println("Stock de mouse: " + mouse.getStock());
		System.out.println("Total de ventas de la tienda: " + tienda.consultarTotalVendido());

		// Resultados finales
		System.out.println("******Resultados finales*******");
		System.out.println("Stock de teclados: " + teclado.getStock());
		System.out.println("Stock de mouses: " + mouse.getStock());
		System.out.println("Total vendido: " + tienda.consultarTotalVendido());
		
		//Adicional: Porcentaje de descuento inválido
		System.out.println("****************Test descuento inválido****************");
		descuento = 120.0;
		precioDescuento = teclado.calcularPrecioConDescuento(descuento);
		System.out.println("******** Producto: " + teclado.getNombre() + "********");
		System.out.println("Precio con " + descuento + "% de descuento: " + precioDescuento);
		System.out.println("Precio Original: " + teclado.getPrecio());
		
		
	}

}
