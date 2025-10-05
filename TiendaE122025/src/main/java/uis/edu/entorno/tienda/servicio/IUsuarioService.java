package uis.edu.entorno.tienda.servicio;

import java.util.List;

import org.springframework.http.ResponseEntity;

import uis.edu.entorno.tienda.modelo.LoginDto;
import uis.edu.entorno.tienda.modelo.Usuario;

public interface IUsuarioService {

	
	//cabeceras de los metodos
	
	//listar usuarios
	
	List<Usuario> getUsuarios();
	
	//Nuevo usuario
	
	Usuario nuevoUsuario(Usuario usuario);
	
	//Buscar usuario
	
	Usuario buscarUsuario (Long id);
	
	//eliminar usuario
	
	int borrarUsuario(Long id);
	
	
	
	//cabecera de los metodos para el logeo
	
	int login(LoginDto usuarioDto);
	
	ResponseEntity<?> ingresar (LoginDto usuarioDto);
	
	
}
