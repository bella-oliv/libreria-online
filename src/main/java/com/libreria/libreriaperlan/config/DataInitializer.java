package com.libreria.libreriaperlan.config;

import com.libreria.libreriaperlan.entity.Libro;  // ✅ CORREGIDO
import com.libreria.libreriaperlan.repository.LibroRepository;  // ✅ CORREGIDO
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private LibroRepository libroRepository;  // ✅ minúscula

    @Override
    public void run(String... args) throws Exception {
        // Verificar si la base de datos está vacía
        if (libroRepository.count() == 0) {
            System.out.println("🔄 Creando datos de prueba...");

            // Crear libros de prueba
            Libro libro1 = new Libro();
            libro1.setTitulo("Cien años de soledad");
            libro1.setAutor("Gabriel García Márquez");
            libro1.setPrecio(25.99);
            libro1.setStock(10);
            libro1.setDescripcion("Una obra maestra del realismo mágico");
            libro1.setImagenUrl("https://images.pexels.com/photos/1275235/pexels-photo-1275235.jpeg");

            Libro libro2 = new Libro();
            libro2.setTitulo("1984");
            libro2.setAutor("George Orwell");
            libro2.setPrecio(19.99);
            libro2.setStock(5);
            libro2.setDescripcion("Una distopía sobre el control totalitario");

            Libro libro3 = new Libro();
            libro3.setTitulo("El Quijote");
            libro3.setAutor("Miguel de Cervantes");
            libro3.setPrecio(29.99);
            libro3.setStock(8);
            libro3.setDescripcion("La obra cumbre de la literatura española");

            // Guardar libros
            libroRepository.save(libro1);
            libroRepository.save(libro2);
            libroRepository.save(libro3);

            System.out.println("✅ Datos de prueba creados: 3 libros");
        }
    }
}