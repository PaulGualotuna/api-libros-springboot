package com.espe.test.controllers;

import com.espe.test.models.entities.Libro;
import com.espe.test.services.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Optional;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/libros") // Ruta base para todas las operaciones
public class LibroController {

    @Autowired
    private LibroService service;

    @GetMapping                // GET /libros
    public ResponseEntity<List<Libro>> listar() {
        return ResponseEntity.ok(service.buscarTodos()); // Lista todos los libros
    }

    @PostMapping               // POST /libros
    public ResponseEntity<?> crear(@Valid @RequestBody Libro libro) {
        Libro libroDB = service.guardar(libro); // Guarda el libro recibido
        return ResponseEntity.status(HttpStatus.CREATED).body(libroDB);
    }

    @PutMapping("/{id}")       // PUT /libros/{id}
    public ResponseEntity<?> editar(@Valid @RequestBody Libro libro, @PathVariable Long id) {
        Optional<Libro> libroOptional = service.buscarPorId(id); // Busca el libro

        if (libroOptional.isPresent()) {
            Libro libroDB = libroOptional.get();
            libroDB.setTitulo(libro.getTitulo());
            libroDB.setAutor(libro.getAutor());
            libroDB.setGenero(libro.getGenero());
            return ResponseEntity.ok(service.guardar(libroDB)); // Guarda cambios
        }

        return ResponseEntity.notFound().build(); // No encontrado
    }

    @DeleteMapping("/{id}")    // DELETE /libros/{id}
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<Libro> libroOptional = service.buscarPorId(id);

        if (libroOptional.isPresent()) {
            service.eliminar(id); // Borra el registro
            return ResponseEntity.noContent().build(); // 204 OK sin cuerpo
        }

        return ResponseEntity.notFound().build(); // Si no existe
    }

    //  NUEVO: Manejo de excepciones de validación
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errors);
    }
}