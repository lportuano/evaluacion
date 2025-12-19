package com.evaluaciones.evaluacion1.repository;

import com.evaluaciones.evaluacion1.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {
    List<Menu> findByNombreContainingIgnoreCase(String nombre);
}