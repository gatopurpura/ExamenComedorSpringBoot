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

import com.mx.ApiRestComedor.Model.Mesas;
import com.mx.ApiRestComedor.Model.Mesero;
import com.mx.ApiRestComedor.Service.MesasServImp;

@RestController
@RequestMapping(path = "WebServiceMesas")
@CrossOrigin
public class MesasWebService {

	@Autowired
	MesasServImp mesasServImp;
	
	//url: http://localhost:9000/WebServiceMesas/mostrarDatos
		@GetMapping(path = "mostrarDatos")
		public List<Mesas> mostrar(){
		    return mesasServImp.mostrar();
		}
		
		    
		//http://localhost:9000/WebServiceMesas/buscar
		 @PostMapping(path = "buscar")
		 public ResponseEntity<?> buscarXid(@RequestBody Mesas mesa) {
		     try {
		         return ResponseEntity.ok(mesasServImp.buscarXid(mesa.getId()));
		     } catch (Exception e) {
		         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		     }
		 }
		 
		//http://localhost:9000/WebServiceMesas/editar
		@PutMapping(path = "editar")
		public ResponseEntity<?> editar(@RequestBody Mesas mesa) throws Exception{
			boolean response = mesasServImp.editar(mesa);
			if (response == false) {
				return new ResponseEntity<String>("No existe ese registro para editar", HttpStatus.OK);
			}else {
				return new ResponseEntity<Mesas>(mesa, HttpStatus.CREATED);
			}
		}
		
		//http://localhost:9000/WebServiceMesas/eliminar
		@PostMapping(path = "eliminar")
		public ResponseEntity<String>eliminar(@RequestBody Mesero mesero) throws Exception{
			boolean response = mesasServImp.eliminar(mesero.getId());
			if (response== false) {
				return new ResponseEntity<String>("No existe ese registro para eliminar", HttpStatus.OK);
			}else {
				return new ResponseEntity<String>("Eliminado correctamente", HttpStatus.OK);
			}
		}
		

		 
		 // url: http://localhost:9000/WebServiceMesas/guardar
	    @PostMapping("/guardar")
	    public ResponseEntity<?> guardar(@RequestBody Mesas mesa) {
	        try {
	            Mesas nueva = mesasServImp.guardar(mesa);
	            return ResponseEntity.ok(nueva);
	        } catch (Exception e) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
	        }
	    }
}
