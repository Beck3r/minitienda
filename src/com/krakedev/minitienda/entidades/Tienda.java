package com.krakedev.minitienda.entidades;

public class Tienda {
	private double totalVendido;

	public double getTotalVendido() {
		return totalVendido;
	}
	
	public boolean vender(Cliente cliente, Producto producto, int cantidad) {
		//totalVendido=0;
		
		if(producto.hayStock(cantidad) == false) {
			System.out.println("LA VENTA NO SE PUDO COMPLETAR, REVISAR STOCK");
			System.out.println(producto.getStock() + " unidades");
			return false;
		}else {
			producto.setStock(producto.getStock()-cantidad);
			totalVendido+= producto.getPrecio()*cantidad;
			System.out.println("!VENTA EXITOSA¡");
			System.out.println("Cliente: " + cliente.getNombre());
			System.out.println("Producto Comprado: "+ producto.getNombre());
			System.out.println("Cantidad Comprada: " + cantidad);
			System.out.println("STOCK RESTANTE: " +producto.getStock());
			return true;
		}
		
	}
	
	public void consultarTotalVendido() {
		System.out.println("TOTAL VENDIDO POR HOY");
		System.out.println("$$$$ " + totalVendido);
		
	}
	
	
}
