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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import uis.edu.entorno.tienda.modelo.Proveedor;
import uis.edu.entorno.tienda.servicio.ProveedorService;


@RestController
@RequestMapping("/proveedor")
public class ProveedorControlador {
	
	@Autowired
	ProveedorService proveedorService;
	
	
	//Listar 
	@GetMapping("/list")
	public List<Proveedor> cargarProveedor(){
		return proveedorService.getProveedor();
	}
	
	//Buscar por ID
	
	@GetMapping("/list/{id}")
	public Proveedor buscarPorId (@PathVariable int id) {
		
		return proveedorService.buscarProveedor(id);
	}
	
	//agregar
	@PostMapping("/")
	
	public ResponseEntity<Proveedor> agregar(@RequestBody Proveedor proveedor){
		Proveedor obj =proveedorService.nuevoProveedor(proveedor);
		
		return new ResponseEntity<> (obj, HttpStatus.OK);
		
	}
	
	//editar 
	@PutMapping("/")
	public ResponseEntity<Proveedor> editar(@RequestBody Proveedor proveedor){
		Proveedor obj =proveedorService.buscarProveedor(proveedor.getId());
		
		if (obj!=null) {
			
			obj.setCiudad(proveedor.getCiudad());
			obj.setDireccion(proveedor.getDireccion());
			obj.setNit(proveedor.getNit());
			obj.setNombre(proveedor.getNombre());
			obj.setTelefono(proveedor.getTelefono());
		
			
			proveedorService.nuevoProveedor(proveedor);
		}else {
			return new ResponseEntity<>(obj, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<> (obj, HttpStatus.OK);
		
	}
	
	//eliminar 
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Proveedor> eliminar(@PathVariable int id){
		Proveedor obj =proveedorService.buscarProveedor(id);
		
		if (obj!=null) {
			proveedorService.borrarProveedor(id);
		}else {
			return new ResponseEntity<>(obj, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return null;
	}


}
