package com.libreria.libreriaperlan.service;

import com.libreria.libreriaperlan.entity.Libro;
import com.libreria.libreriaperlan.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    // CREATE - Guardar nuevo libro
    public Libro guardarLibro(Libro libro) {
        return libroRepository.save(libro);
    }

    // READ - Obtener todos los libros
    public List<Libro> obtenerTodosLosLibros() {
        return libroRepository.findAll();
    }

    // READ - Obtener libro por ID
    public Optional<Libro> obtenerLibroPorId(Long id) {
        return libroRepository.findById(id);
    }

    // UPDATE - Actualizar libro existente
    public Libro actualizarLibro(Long id, Libro libroActualizado) {
        return libroRepository.findById(id)
                .map(libro -> {
                    libro.setTitulo(libroActualizado.getTitulo());
                    libro.setAutor(libroActualizado.getAutor());
                    libro.setIsbn(libroActualizado.getIsbn());
                    libro.setDescripcion(libroActualizado.getDescripcion());
                    libro.setPrecio(libroActualizado.getPrecio());
                    libro.setStock(libroActualizado.getStock());
                    libro.setImagenUrl(libroActualizado.getImagenUrl());
                    return libroRepository.save(libro);
                })
                .orElseGet(() -> {
                    libroActualizado.setId(id);
                    return libroRepository.save(libroActualizado);
                });
    }

    // DELETE - Eliminar libro
    public void eliminarLibro(Long id) {
        libroRepository.deleteById(id);
    }

    // Búsqueda
    public List<Libro> buscarLibros(String busqueda) {
        return libroRepository.findByTituloContainingIgnoreCase(busqueda);
    }
}