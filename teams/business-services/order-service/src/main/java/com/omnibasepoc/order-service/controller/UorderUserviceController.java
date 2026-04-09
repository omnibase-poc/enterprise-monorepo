package com.omnibasepoc.order-service.controller;

import com.omnibasepoc.order-service.model.UorderUservice;
import com.omnibasepoc.order-service.service.UorderUserviceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/order-services")
public class UorderUserviceController {

    private final UorderUserviceService service;

    public UorderUserviceController(UorderUserviceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<UorderUservice>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UorderUservice> getById(@PathVariable String id) {
        return service.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UorderUservice> create(@RequestBody UorderUservice entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UorderUservice> update(@PathVariable String id, @RequestBody UorderUservice entity) {
        entity.setId(id);
        return ResponseEntity.ok(service.save(entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
