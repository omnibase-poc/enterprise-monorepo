package com.omnibasepoc.auth-service.controller;

import com.omnibasepoc.auth-service.model.UauthUservice;
import com.omnibasepoc.auth-service.service.UauthUserviceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/auth-services")
public class UauthUserviceController {

    private final UauthUserviceService service;

    public UauthUserviceController(UauthUserviceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<UauthUservice>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UauthUservice> getById(@PathVariable String id) {
        return service.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UauthUservice> create(@RequestBody UauthUservice entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UauthUservice> update(@PathVariable String id, @RequestBody UauthUservice entity) {
        entity.setId(id);
        return ResponseEntity.ok(service.save(entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
