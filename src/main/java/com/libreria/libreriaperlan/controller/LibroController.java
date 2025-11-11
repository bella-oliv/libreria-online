package com.libreria.libreriaperlan.controller;

import com.libreria.libreriaperlan.entity.Libro;
import com.libreria.libreriaperlan.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    // Página principal - Lista todos los libros
    @GetMapping
    public String listarLibros(Model model) {
        List<Libro> libros = libroService.obtenerTodosLosLibros();
        model.addAttribute("libros", libros);
        return "libros/lista";
    }

    // Formulario para crear nuevo libro
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("libro", new Libro());
        model.addAttribute("modo", "crear");
        return "libros/formulario";
    }

    // Guardar nuevo libro
    @PostMapping("/guardar")
    public String guardarLibro(@ModelAttribute Libro libro, RedirectAttributes redirectAttributes) {
        libroService.guardarLibro(libro);
        redirectAttributes.addFlashAttribute("mensaje", "Libro creado exitosamente!");
        redirectAttributes.addFlashAttribute("tipo", "success");
        return "redirect:/libros";
    }

    // Formulario para editar libro
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Libro libro = libroService.obtenerLibroPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("ID de libro inválido: " + id));
        model.addAttribute("libro", libro);
        model.addAttribute("modo", "editar");
        return "libros/formulario";
    }

    // Actualizar libro existente
    @PostMapping("/actualizar/{id}")
    public String actualizarLibro(@PathVariable Long id, @ModelAttribute Libro libro, RedirectAttributes redirectAttributes) {
        libroService.actualizarLibro(id, libro);
        redirectAttributes.addFlashAttribute("mensaje", "Libro actualizado exitosamente!");
        redirectAttributes.addFlashAttribute("tipo", "success");
        return "redirect:/libros";
    }

    // Eliminar libro
    @GetMapping("/eliminar/{id}")
    public String eliminarLibro(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        libroService.eliminarLibro(id);
        redirectAttributes.addFlashAttribute("mensaje", "Libro eliminado exitosamente!");
        redirectAttributes.addFlashAttribute("tipo", "success");
        return "redirect:/libros";
    }

    // Ver detalles de un libro
    @GetMapping("/ver/{id}")
    public String verLibro(@PathVariable Long id, Model model) {
        Libro libro = libroService.obtenerLibroPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("ID de libro inválido: " + id));
        model.addAttribute("libro", libro);
        return "libros/detalle";
    }
}