package com.libreria.libreriaperlan.controller;

import com.libreria.libreriaperlan.entity.Libro;
import com.libreria.libreriaperlan.repository.LibroRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private LibroRepository libroRepository;

    // Redirecciones para /admin
    @GetMapping("")
    public String adminRedirect() {
        return "redirect:/admin/panel";
    }

    @GetMapping("/")
    public String adminRoot() {
        return "redirect:/admin/panel";
    }

    // Panel principal
    @GetMapping("/panel")
    public String panelAdmin(Model model) {
        // Agregar estadísticas al modelo
        long totalLibros = libroRepository.count();
        model.addAttribute("totalLibros", totalLibros);
        return "admin/panel";
    }

    // Formulario para nuevo libro
    @GetMapping("/libros/nuevo")
    public String nuevoLibroForm(Model model) {
        return "admin/nuevo-libro";
    }

    // ✅ ACTUALIZA ESTE MÉTODO PARA GUARDAR EN BD:
    @PostMapping("/libros/guardar")
    public String guardarLibro(
            @RequestParam String titulo,
            @RequestParam String autor,
            @RequestParam Double precio,
            @RequestParam Integer stock,
            @RequestParam(required = false) String isbn,
            @RequestParam(required = false) String descripcion,
            @RequestParam(required = false) String imagenUrl,
            Model model) {

        // Crear y guardar el libro en la base de datos
        Libro libro = new Libro();
        libro.setTitulo(titulo);
        libro.setAutor(autor);
        libro.setPrecio(precio);
        libro.setStock(stock);
        libro.setIsbn(isbn);
        libro.setDescripcion(descripcion);
        libro.setImagenUrl(imagenUrl);


        libroRepository.save(libro);

        System.out.println("✅ Libro guardado en BD: " + titulo);

        return "redirect:/admin/panel?success=Libro '" + titulo + "' guardado correctamente";
    }

    @GetMapping("/categorias")
    public String gestionCategorias(Model model) {
        return "admin/categorias";
    }
}