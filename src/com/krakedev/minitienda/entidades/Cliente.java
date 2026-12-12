package com.krakedev.minitienda.entidades;

public class Cliente {
	
	private String nombre;
	private Direccion direccion;
	
	public Cliente(String nombre, String callePrincipal, String numero) {
		this.nombre = nombre;
		Direccion direc = new Direccion(callePrincipal,numero);
		this.direccion = direc;
	}
	
	public void mostrarDatos() {
		System.out.println("*//*/*/*/*/*/*/*/*/*/*/**/*/*/*/*/*/**");
		System.out.println("CLIENTE");
		System.out.println("Nombre Cliente: " + nombre);
		System.out.println("Direccion: " + direccion.getCallePrincipal());
		System.out.println("*//*/*/*/*/*/*/*/*/*/*/**/*/*/*/*/*/**");
	}
}
