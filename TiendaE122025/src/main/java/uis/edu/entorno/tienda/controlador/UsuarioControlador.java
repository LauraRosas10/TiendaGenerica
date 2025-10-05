package uis.edu.entorno.tienda.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.RequestBody;

import uis.edu.entorno.tienda.modelo.LoginDto;
import uis.edu.entorno.tienda.modelo.Usuario;
import uis.edu.entorno.tienda.servicio.UsuarioService;

@RestController
public class UsuarioControlador {
	
	
	//Atributos
	@Autowired
	UsuarioService usuarioService;
	
	//Listar usuarios
	@GetMapping("/list")
	public List<Usuario> cargarUsuario(){
		return usuarioService.getUsuarios();
	}
	
	//Buscar por ID
	
	@GetMapping("/list/{id}")
	public Usuario buscarPorId (@PathVariable Long id) {
		
		return usuarioService.buscarUsuario(id);
	}
	
	//agregar un usuario
	@PostMapping("/")
	
	public ResponseEntity<Usuario> agregar(@RequestBody Usuario usuario){
		Usuario obj =usuarioService.nuevoUsuario(usuario);
		
		return new ResponseEntity<> (obj, HttpStatus.OK);
		
	}
	
	//editar usuario
	
	@PutMapping("/")
	public ResponseEntity<Usuario> editar(@RequestBody Usuario usuario){
		Usuario obj =usuarioService.buscarUsuario(usuario.getId());
		
		if (obj!=null) {
			
			obj.setEmail(usuario.getEmail());
			obj.setIdTipoDocumento(usuario.getIdTipoDocumento());
			obj.setNombre(usuario.getNombre());
			obj.setNombreUsuario(usuario.getNombreUsuario());
			obj.setNumeroDocumento(usuario.getNumeroDocumento());
			obj.setPassword(usuario.getPassword());
			
			usuarioService.nuevoUsuario(obj);
		}else {
			return new ResponseEntity<>(obj, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<> (obj, HttpStatus.OK);
		
	}
	
	//eliminar usuario
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Usuario> eliminar(@PathVariable Long id){
		Usuario obj =usuarioService.buscarUsuario(id);
		
		if (obj!=null) {
			usuarioService.borrarUsuario(id);
		}else {
			return new ResponseEntity<>(obj, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return null;
	}
	
	//LOGIN
	
	@PostMapping("/loginclient") 
	public int login(@RequestBody LoginDto usuario) {
		int responseLogin = usuarioService.login(usuario);
		return responseLogin;
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> loginCliente (@RequestBody LoginDto usuario){
		
		return usuarioService.ingresar(usuario);
	}

}
