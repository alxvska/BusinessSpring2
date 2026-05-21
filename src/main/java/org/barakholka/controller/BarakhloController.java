package org.barakholka.controller;

import jakarta.validation.Valid;
import org.barakholka.entity.Barakhlo;
import org.barakholka.enums.BarakhloCategory;
import org.barakholka.exception.RandomDeleteException;
import org.barakholka.service.BarakhloService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.barakholka.dto.ErrorResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class BarakhloController {
    private final BarakhloService service;

    public BarakhloController(BarakhloService service) {
        this.service = service;
    }

    @GetMapping
    public List<Barakhlo> getAll (@RequestParam(required = false)
    BarakhloCategory category) {
        return service.getAll(category);
    }

    @GetMapping("/{id}")
    public Barakhlo getById(@PathVariable Long id, @RequestHeader(value = "Auth", required = true) String token) {
        System.out.println(token);
        if (!"bearer qwerty12345678".equals(token)) {
            throw new RuntimeException("invalid token");
        }
        return service.getById(id);

    }

    @PostMapping
    public void create(@Valid @RequestBody Barakhlo item) {
        service.create(item);
    }

    @PutMapping("/{id}")
    public void update (@PathVariable Long id, @Valid @RequestBody Barakhlo updated) {
        service.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete (@PathVariable Long id) {
        service.delete(id);
    }


    @ExceptionHandler(RandomDeleteException.class)
    public ResponseEntity<ErrorResponse> handleRandomDelete(RandomDeleteException ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, ex.getMessage()));
    }
}
