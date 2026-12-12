package com.krakedev.minitienda.entidades;

public class Direccion {
	private String callePrincipal;
	private String numero;

	public Direccion(String callePrincipal, String numero) {
		this.callePrincipal = callePrincipal;
		this.numero = numero;
	}

	public String getCallePrincipal() {
		return callePrincipal;
	}

	public void setCallePrincipal(String callePrincipal) {
		this.callePrincipal = callePrincipal;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}
	
	
}
