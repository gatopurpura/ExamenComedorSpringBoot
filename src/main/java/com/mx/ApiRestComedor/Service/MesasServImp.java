package com.mx.ApiRestComedor.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestComedor.Dao.MesasDao;
import com.mx.ApiRestComedor.Model.Mesas;
import com.mx.ApiRestComedor.Model.Mesero;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class MesasServImp {

	@Autowired
	MesasDao mesasDao;

	    @PersistenceContext private EntityManager em;
	
	@Transactional(readOnly = true)
	public List<Mesas> mostrar() {
	    return mesasDao.findAll();
	}
	
	
	
	public Mesas buscarXid(Integer id) throws Exception {
	    return mesasDao.findById(id)
	            .orElseThrow(() -> new Exception("No existe la mesa con id: " + id));
	}
	
	@Transactional
	public boolean editar(Mesas mesas) throws Exception {
		if (buscarXid(mesas.getId())!=null) {
			mesasDao.save(mesas);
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
			mesasDao.deleteById(id);
			return true;
		}
	}

    @Transactional(rollbackFor = Exception.class)
    public Mesas guardar(Mesas mesa) throws Exception {
        if (mesa.getId() == null)         throw new Exception("El ID_MESA es obligatorio");
        if (mesa.getNumMesa() == null)    throw new Exception("El NUM_MESA es obligatorio");
        if (mesa.getMesero() == null || mesa.getMesero().getId() == null)
            throw new Exception("Debes enviar un ID_MESERO válido");

        // ID_MESA no repetido
        if (em.find(Mesas.class, mesa.getId()) != null)
            throw new Exception("El ID_MESA ya existe, elige otro");

        // NUM_MESA no repetido
        if (mesasDao.existsNumMesa(mesa.getNumMesa()))
            throw new Exception("El NUM_MESA ya existe, elige otro");

        // ID_MESERO debe existir
        Integer idMesero = mesa.getMesero().getId();
        Mesero mesero = em.find(Mesero.class, idMesero);
        if (mesero == null)
            throw new Exception("El ID_MESERO no existe");

        mesa.setMesero(mesero);

        return mesasDao.save(mesa);
    }

    @Transactional(rollbackFor = Exception.class)
    public Mesas actualizar(Mesas mesa) throws Exception {
        if (mesa.getId() == null) throw new Exception("ID_MESA requerido para actualizar");
        Mesas actual = em.find(Mesas.class, mesa.getId());
        if (actual == null) throw new Exception("No existe la mesa con ID: " + mesa.getId());

        if (mesa.getNumMesa() == null) throw new Exception("NUM_MESA es obligatorio");
        if (mesasDao.existsNumMesaExcluyendoId(mesa.getNumMesa(), mesa.getId()))
            throw new Exception("Ya existe otra mesa con ese NUM_MESA");

        if (mesa.getMesero() == null || mesa.getMesero().getId() == null)
            throw new Exception("Debes enviar un ID_MESERO válido");
        Mesero mesero = em.find(Mesero.class, mesa.getMesero().getId());
        if (mesero == null) throw new Exception("El ID_MESERO no existe");

        actual.setNumMesa(mesa.getNumMesa());
        actual.setNumSillas(mesa.getNumSillas());
        actual.setMesero(mesero);

        return mesasDao.save(actual);
    }	    
	    
	
}
