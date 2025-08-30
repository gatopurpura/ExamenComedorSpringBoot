package com.mx.ApiRestComedor.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestComedor.Dao.MeseroDao;
import com.mx.ApiRestComedor.Model.Mesero;


@Service
public class MeseroServImp {

	@Autowired
	MeseroDao meseroDao;
	
	@Transactional(readOnly = true)
	public List<Mesero> mostrar() {
	    return meseroDao.findAll();
	}
	
	public Mesero guardar(Mesero mesero) throws Exception {
		
	    if (mesero.getId() == null) {
	        throw new Exception("El ID es obligatorio");
	    }
	    if (meseroDao.existsById(mesero.getId())) {
	        throw new Exception("El ID ya existe, elige otro");
	    }

	    // Normaliza
	    String nombre = normalize(mesero.getNombre());
	    String app    = normalize(mesero.getApp());
	    String apm    = normalize(mesero.getApm());

	    if (meseroDao.existsNombreCompletoCI(nombre, app, apm)) {
	        throw new Exception("El nombre completo ya existe, elige otro");
	    }

	    mesero.setNombre(nombre);
	    mesero.setApp(app);
	    mesero.setApm(apm);

	    return meseroDao.save(mesero);
	}

	private String normalize(String s) {
	    if (s == null) return null;
	    // quita espacios extras y deja un solo espacio entre palabras
	    return s.trim().replaceAll("\\s+", " ");
    }
	
	public Mesero buscarXid(Integer id) throws Exception {
	    return meseroDao.findById(id)
	            .orElseThrow(() -> new Exception("No existe el mesero con id: " + id));
	}
	
	@Transactional
	public boolean editar(Mesero mesero) throws Exception {
		if (buscarXid(mesero.getId())!=null) {
			meseroDao.save(mesero);
			return true;
		}else {
			return false;
		}
		
	}
	
	@Transactional
	public boolean eliminar(Integer id) throws Exception {
		if (buscarXid(id)==null) {
			return false;
		}else {
			meseroDao.deleteById(id);
			return true;
		}
	}
}
