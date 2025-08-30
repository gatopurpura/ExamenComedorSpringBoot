package com.mx.ApiRestComedor.Dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mx.ApiRestComedor.Model.Mesero;

public interface MeseroDao extends JpaRepository<Mesero, Integer>{

	 @Query("""
		        SELECT COUNT(m) > 0
		        FROM Mesero m
		        WHERE UPPER(TRIM(m.nombre)) = UPPER(TRIM(:nombre))
		          AND UPPER(TRIM(m.app))    = UPPER(TRIM(:app))
		          AND UPPER(TRIM(m.apm))    = UPPER(TRIM(:apm))
		    """)
		    boolean existsNombreCompletoCI(@Param("nombre") String nombre,
		                                   @Param("app") String app,
		                                   @Param("apm") String apm); 
	
	Optional<Mesero> findByNombre(String nombre);

	    boolean existsByNombreAndAppAndApm(String nombre, String app, String apm);

	    boolean existsByNombreAndAppAndApmAndIdNot(String nombre, String app, String apm, Integer id);
}
