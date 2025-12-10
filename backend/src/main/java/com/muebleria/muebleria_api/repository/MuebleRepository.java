package com.muebleria.muebleria_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.muebleria.muebleria_api.model.Mueble;

@Repository 
public interface MuebleRepository extends JpaRepository<Mueble, Long> {

}