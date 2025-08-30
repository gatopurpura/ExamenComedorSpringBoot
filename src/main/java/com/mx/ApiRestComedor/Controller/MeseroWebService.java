package com.mx.ApiRestComedor.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestComedor.Model.Mesero;
import com.mx.ApiRestComedor.Service.MeseroServImp;

@RestController
@RequestMapping(path = "WebServiceMesero")
@CrossOrigin
public class MeseroWebService {

	@Autowired
	MeseroServImp meseroServImp;
	//url: http://localhost:9000/WebServiceMesero/mostrarDatos
	@GetMapping(path = "mostrarDatos")
	public List<Mesero> mostrar(){
	    return meseroServImp.mostrar();
	}
	
	//url: http://localhost:9000/WebServiceMesero/guardar
	@PostMapping("guardar")
    public ResponseEntity<?> guardar(@RequestBody Mesero mesero) {
        try {
            Mesero nuevo = meseroServImp.guardar(mesero);
            return ResponseEntity.ok(nuevo);

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }
	    
	//http://localhost:9000/WebServiceMesero/buscar
	 @PostMapping(path = "buscar")
	 public ResponseEntity<?> buscarXid(@RequestBody Mesero mesero) {
	     try {
	         return ResponseEntity.ok(meseroServImp.buscarXid(mesero.getId()));
	     } catch (Exception e) {
	         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	     }
	 }
	 
	//http://localhost:9000/WebServiceMesero/editar
	@PutMapping(path = "editar")
	public ResponseEntity<?> editar(@RequestBody Mesero mesero) throws Exception{
		boolean response = meseroServImp.editar(mesero);
		if (response == false) {
			return new ResponseEntity<String>("No existe ese registro para editar", HttpStatus.OK);
		}else {
			return new ResponseEntity<Mesero>(mesero, HttpStatus.CREATED);
		}
	}
	
	//http://localhost:9000/WebServiceMesero/eliminar
	@PostMapping(path = "eliminar")
	public ResponseEntity<String>eliminar(@RequestBody Mesero mesero) throws Exception{
		boolean response = meseroServImp.eliminar(mesero.getId());
		if (response== false) {
			return new ResponseEntity<String>("No existe ese registro para eliminar", HttpStatus.OK);
		}else {
			return new ResponseEntity<String>("Eliminado correctamente", HttpStatus.OK);
		}
	}
}
