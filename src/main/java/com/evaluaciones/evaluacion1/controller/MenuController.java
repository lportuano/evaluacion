package com.evaluaciones.evaluacion1.controller;

import com.evaluaciones.evaluacion1.entity.Menu;
import com.evaluaciones.evaluacion1.service.MenuService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    // LEER - Mostrar lista de menús
    @GetMapping
    public String listaMenu(@RequestParam(name = "buscarMenu", required = false, defaultValue = "") String buscarMenu, Model model){
        List<Menu> menus = menuService.buscarMenuPorNombre(buscarMenu);
        model.addAttribute("buscarMenu", buscarMenu);
        model.addAttribute("menus", menus);
        return "pages/tablaMenu"; // Cambiado de ListaLibros a tablaMenu
    }

    // Mostrar Menu
    @GetMapping("/formMenu")
    public String formularioMenu(Model model){
        Menu menu = new Menu();
        model.addAttribute("menu", menu);
        return "pages/registrarMenu";
    }

    // Guardar nuevo menú
    @PostMapping("/registrarMenu")
    public String guardarMenu(@Valid @ModelAttribute Menu menu){
        menuService.guardarMenu(menu);
        return "redirect:/menu";
    }

    // Actualizar
    @GetMapping("/actualizarMenu/{id}")
    public String editarMenu(@PathVariable Long id, Model model){
        Menu menu = menuService.buscarMenuById(id)
                .orElseThrow(() -> new RuntimeException("Menú no encontrado con ID: " + id));
        model.addAttribute("menu", menu);
        return "pages/registrarMenu";
    }

    // Eliminar menú
    @DeleteMapping("/eliminarMenu/{id}")
    public String eliminarMenu(@PathVariable Long id){
        menuService.eliminarMenu(id);
        return "redirect:/menu";
    }

}