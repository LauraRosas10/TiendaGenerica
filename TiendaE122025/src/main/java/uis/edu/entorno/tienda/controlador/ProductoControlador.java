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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import uis.edu.entorno.tienda.modelo.Producto;
import uis.edu.entorno.tienda.servicio.ProductoService;

@RestController
@RequestMapping("/producto")
public class ProductoControlador {

	//Atributos
	@Autowired
	ProductoService productoService;
	
	//Listar 
	@GetMapping("/list")
	public List<Producto> cargarProductos(){
		return productoService.getProdcutos();
	}
	
	//Buscar por ID
	
	@GetMapping("/list/{id}")
	public Producto buscarPorId (@PathVariable int id) {
		
		return productoService.buscarProducto(id);
	}
	
	//agregar
	@PostMapping("/")
	
	public ResponseEntity<Producto> agregar(@RequestBody Producto producto){
		Producto obj =productoService.nuevoProducto(producto);
		
		return new ResponseEntity<> (obj, HttpStatus.OK);
		
	}
	
	//editar 
	@PutMapping("/")
	public ResponseEntity<Producto> editar(@RequestBody Producto producto){
		Producto obj =productoService.buscarProducto(producto.getId());
		
		if (obj!=null) {
			
			obj.setIvaCompra(producto.getIvaCompra());
			obj.setNombre(producto.getNombre());
			obj.setPrecioCompra(producto.getPrecioCompra());
			obj.setPrecioVenta(producto.getPrecioVenta());
			obj.setIdProveedor(producto.getIdProveedor());
		
			
			productoService.nuevoProducto(obj);
		}else {
			return new ResponseEntity<>(obj, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<> (obj, HttpStatus.OK);
		
	}
	
	//eliminar 
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Producto> eliminar(@PathVariable int id){
		Producto obj =productoService.buscarProducto(id);
		
		if (obj!=null) {
			productoService.borrarProducto(id);
		}else {
			return new ResponseEntity<>(obj, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return null;
	}

}
