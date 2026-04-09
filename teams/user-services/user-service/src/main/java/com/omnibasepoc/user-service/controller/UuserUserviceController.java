package com.omnibasepoc.user-service.controller;

import com.omnibasepoc.user-service.model.UuserUservice;
import com.omnibasepoc.user-service.service.UuserUserviceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/user-services")
public class UuserUserviceController {

    private final UuserUserviceService service;

    public UuserUserviceController(UuserUserviceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<UuserUservice>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UuserUservice> getById(@PathVariable String id) {
        return service.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UuserUservice> create(@RequestBody UuserUservice entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UuserUservice> update(@PathVariable String id, @RequestBody UuserUservice entity) {
        entity.setId(id);
        return ResponseEntity.ok(service.save(entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
