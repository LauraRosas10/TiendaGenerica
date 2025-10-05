package uis.edu.entorno.tienda.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import uis.edu.entorno.tienda.modelo.Usuario;

public interface UsuarioRepositorio  extends JpaRepository<Usuario, Long>{

	//para el login se agrega
	
	//JPQL: Se hace la consulta sobre la clase
	
	//nos dice cuantos registros hay con ese nombre y password
	
	//Estamos trabajando con el modelo Usuario, donde se utilizan los atributos de este
	@Query("SELECT COUNT(u) FROM Usuario u WHERE u.nombreUsuario = :nombreUsuario AND u.password = :password")
	Integer findByNombreUsuarioAndPassword(@Param("nombreUsuario") String nombreUsuario,
	                                       @Param("password") String password);	
	
	
	//Nos recupera el objeto usuario por completo con las coincidencias
	@Query("select u from Usuario as u where u.nombreUsuario =:nombreUsuario and u.password=:password")
	Usuario findByNameAndPassword (@Param("nombreUsuario") String nombreUsuario, 
			@Param("password") String password);	
	
	//metodo para verificar que ese correo ya existe
	
	@Query("select u from Usuario as u where u.nombreUsuario = :nombreUsuario")
	Usuario findByEmailJPQL(@Param("nombreUsuario") String nombreUsuario);

	//se utilizan las query por la notacion de los atributos, ya que es complejo la toma de mayuscula
	//por ende se define de esta forma, ya que no se aplica directamente el metodo
}
