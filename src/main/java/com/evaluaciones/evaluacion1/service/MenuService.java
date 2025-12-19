package com.evaluaciones.evaluacion1.service;

import com.evaluaciones.evaluacion1.entity.Menu;
import com.evaluaciones.evaluacion1.repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class MenuService {

    @Autowired
    private MenuRepository menuRepository;

    // Leer todos los menús
    public List<Menu> mostrarMenus(){
        return menuRepository.findAll();
    }

    // Buscar por ID
    public Optional<Menu> buscarMenuById(Long id){
        return menuRepository.findById(id);
    }

    // Buscar por nombre
    public List<Menu> buscarMenuPorNombre(String buscarMenu){
        if(buscarMenu == null || buscarMenu.isEmpty()){
            return menuRepository.findAll();
        }else{
            return menuRepository.findByNombreContainingIgnoreCase(buscarMenu);
        }
    }

    // Guardar menú
    public Menu guardarMenu(Menu menu){
        menuRepository.save(menu);
        return menu;
    }

    // Actualizar menú
    public Menu actualizarMenu(Long id, Menu menu){
        Menu menuExistente = buscarMenuById(id)
                .orElseThrow(() -> new RuntimeException("Menú no encontrado"));
        menuExistente.setNombre(menu.getNombre());
        menuExistente.setDescripcion(menu.getDescripcion());
        menuExistente.setPrecio(menu.getPrecio());
        menuExistente.setCategoria(menu.getCategoria());
        menuExistente.setDisponibilidad(menu.getDisponibilidad());
        return menuRepository.save(menuExistente);
    }

    // Eliminar menú
    public void eliminarMenu(Long id){
        Menu menu = buscarMenuById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Menú no encontrado"
                ));
        menuRepository.delete(menu);
    }
}