package uis.edu.entorno.tienda.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import uis.edu.entorno.tienda.modelo.Proveedor;
import uis.edu.entorno.tienda.repositorio.ProveedorRepositorio;

@Service
@Transactional
public class ProveedorService implements IProveedorService{

	@Autowired
	ProveedorRepositorio proveedorRepositorio;

	@Override
	public List<Proveedor> getProveedor() {
		
		return proveedorRepositorio.findAll();
	}

	@Override
	public Proveedor nuevoProveedor(Proveedor proveedor) {
		return proveedorRepositorio.save(proveedor);
	}

	@Override
	public Proveedor buscarProveedor(int id) {
		Proveedor proveedor=null;
		
		proveedor=proveedorRepositorio.findById(id).orElse(null);
		
		if (proveedor==null) {
			return null;
			
		}
		return proveedor ;
	}

	@Override
	public int borrarProveedor(int id) {
		 proveedorRepositorio.deleteById(id);
		return 1;
	}
	
}
