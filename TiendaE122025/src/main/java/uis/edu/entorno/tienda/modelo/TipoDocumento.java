package uis.edu.entorno.tienda.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name=TipoDocumento.TABLE_NAME)
public class TipoDocumento {

	public static final String TABLE_NAME="tipodocumento";
	
	//Atributos
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name="tipo")
	private String tipo;

	
	//constructor
	public TipoDocumento() {
		
	}

	public TipoDocumento(long id, String tipo) {
		
		this.id = id;
		this.tipo = tipo;
	}
	
	//get y set

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	
	
	
	
	
	
	
}
