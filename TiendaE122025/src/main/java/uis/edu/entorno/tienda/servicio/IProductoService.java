package uis.edu.entorno.tienda.servicio;

import java.util.List;

import uis.edu.entorno.tienda.modelo.Producto;


public interface IProductoService {
	
	//listar productos
	List<Producto> getProdcutos();
	
	//Nuevo prodcucto
	
	Producto nuevoProducto(Producto producto);
	
	//Buscar producto
	
	Producto buscarProducto (int id);
	
	//eliminar producto
	
	int borrarProducto(int id);
}
