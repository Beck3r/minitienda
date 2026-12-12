package com.krakedev.minitienda.test;

import com.krakedev.minitienda.entidades.Cliente;
import com.krakedev.minitienda.entidades.Producto;
import com.krakedev.minitienda.entidades.Tienda;

public class TestTienda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cliente cli = new Cliente("Ana", "Av. Central","123");
		cli.mostrarDatos();
		System.out.println("");
		System.out.println("PRODUCTOS");
		Producto pro = new Producto("Teclado", 20.00,8);
		Producto pro2 = new Producto("Mouse", 10.00,4);
		System.out.println("");
		System.out.println("CALCULAR DESCUENTO");
		System.out.println(pro.calcularPrecioConDescuento(10));
		System.out.println("PRECIO SIGUE IGUAL");
		System.out.println(pro.getPrecio());
//		System.out.println(pro.hayStock(2));
//		System.out.println(pro.hayStock(10));
//		System.out.println(pro.calcularPrecioConDescuento(120));
		
		System.out.println("");
		System.out.println("");
		
		Tienda tiendita = new Tienda();
		System.out.println("");
		
		System.out.println("VENDER 2 TECLADOS");
		tiendita.vender(cli, pro, 2);
		System.out.println("VENDER 10 TECLADOS");
		tiendita.vender(cli, pro, 10);
		System.out.println("VENDER 1 MOUSE");
		tiendita.vender(cli, pro2, 1);
//		System.out.println("VENDER 1 MOUSE MAS (PRUEBA PERSONAL)");
//		tiendita.vender(cli, pro2, 2);
		System.out.println("STOCK FINAL" + "\nTeclados: " +pro.getStock()+ 
				"\nMouse: "+ pro2.getStock());
		tiendita.consultarTotalVendido();
		
	}

}
