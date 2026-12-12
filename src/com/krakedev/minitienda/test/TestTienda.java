package com.krakedev.minitienda.test;

import com.krakedev.minitienda.entidades.Cliente;
import com.krakedev.minitienda.entidades.Producto;
import com.krakedev.minitienda.entidades.Tienda;

public class TestTienda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cliente cli = new Cliente("Ana", "Av. Central","123");
		cli.mostrarDatos();
		
		Producto pro = new Producto("Saco de Arroz", 20.00,8);
		System.out.println(pro.calcularPrecioConDescuento(10));
		System.out.println(pro.getPrecio());
		System.out.println(pro.hayStock(2));
		System.out.println(pro.hayStock(10));
		System.out.println(pro.calcularPrecioConDescuento(120));
		
		Tienda tiendita = new Tienda();
		tiendita.vender(cli, pro, 5);
		tiendita.consultarTotalVendido();
		
	}

}
