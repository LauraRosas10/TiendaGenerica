package uis.edu.entorno.tienda.modelo;

import jakarta.persistence.Column;

public class LoginDto {
	
	//atributos
	@Column(name = "nombreUsuario") 
	private String nombreUsuario;
	
	private String password;

	//get y set

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public LoginDto() {
		super();
	}
	
	

	
	
	

}
