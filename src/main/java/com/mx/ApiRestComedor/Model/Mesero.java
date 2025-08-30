package com.mx.ApiRestComedor.Model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "MESERO")
public class Mesero {

	@Id
	@Column(name = "ID")
	private Integer id;
	
	@Column(name = "NOMBRE")
	private String nombre;
	
	@Column(name ="APP")
	private String app;
	
	@Column(name = "APM")
	private String apm;
	
	@Column(name = "SUELDO")
	private Float sueldo;
	
	//Cardinalidad o relación --- Un mesero tiene muchas mesas
	@OneToMany(mappedBy = "mesero", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<Mesas> listaMesas = new ArrayList<>();
		
		
}
