package com.libreria.libreriaperlan.controller;

import com.libreria.libreriaperlan.entity.Libro;
import com.libreria.libreriaperlan.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/catalogo")
public class CatalogoController {

    @Autowired
    private LibroService libroService;

    @GetMapping
    public String mostrarCatalogo(@RequestParam(required = false) String busqueda,
                                  Model model) {
        List<Libro> libros;

        if (busqueda != null && !busqueda.trim().isEmpty()) {
            libros = libroService.buscarLibros(busqueda);
            model.addAttribute("busqueda", busqueda);
        } else {
            libros = libroService.obtenerTodosLosLibros();
        }

        model.addAttribute("libros", libros);
        return "catalogo";
    }

    @GetMapping("/{id}")
    public String verDetalleLibro(@PathVariable Long id, Model model) {
        Optional<Libro> libroOpt = libroService.obtenerLibroPorId(id);

        if (libroOpt.isPresent()) {
            model.addAttribute("libro", libroOpt.get());
            return "detalle-libro";
        } else {
            return "redirect:/catalogo";
        }
    }
}