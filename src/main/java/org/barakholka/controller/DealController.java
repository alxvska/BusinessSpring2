package org.barakholka.controller;

import jakarta.validation.Valid;
import org.barakholka.entity.Deal;
import org.barakholka.enums.DealStatus;
import org.barakholka.service.DealService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/deals")
public class DealController {

    private final DealService service;

    public DealController(DealService service) {
        this.service = service;
    }

    @GetMapping
    public List<Deal> getAll(@RequestParam(required = false) DealStatus status) {
        return service.getAll(status);
    }

    @GetMapping("/{id}")
    public Deal getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/item/{itemId}")
    public List<Deal> getByItemId(@PathVariable Long itemId) {
        return service.getByItemId(itemId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@Valid @RequestBody Deal deal) {
        service.create(deal);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @Valid @RequestBody Deal updated) {
        service.update(id, updated);
    }

    @PatchMapping("/{id}/status")
    public void updateStatus(@PathVariable Long id,
                             @RequestBody Map<String, String> body) {
        DealStatus newStatus = DealStatus.valueOf(body.get("status").toUpperCase());
        service.updateStatus(id, newStatus);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
