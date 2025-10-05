package uis.edu.entorno.tienda.servicio;

import java.util.List;

import uis.edu.entorno.tienda.modelo.Proveedor;



public interface IProveedorService {

	//listar 
	List<Proveedor> getProveedor();
	
	//Nuevo 
	
	Proveedor nuevoProveedor(Proveedor proveedor);
	
	//Buscar 
	
	Proveedor buscarProveedor (int id);
	
	//eliminar 
	
	int borrarProveedor(int id);
	
}
