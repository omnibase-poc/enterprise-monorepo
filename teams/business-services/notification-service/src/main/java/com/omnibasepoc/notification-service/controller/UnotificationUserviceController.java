package com.omnibasepoc.notification-service.controller;

import com.omnibasepoc.notification-service.model.UnotificationUservice;
import com.omnibasepoc.notification-service.service.UnotificationUserviceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/notification-services")
public class UnotificationUserviceController {

    private final UnotificationUserviceService service;

    public UnotificationUserviceController(UnotificationUserviceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<UnotificationUservice>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UnotificationUservice> getById(@PathVariable String id) {
        return service.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UnotificationUservice> create(@RequestBody UnotificationUservice entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UnotificationUservice> update(@PathVariable String id, @RequestBody UnotificationUservice entity) {
        entity.setId(id);
        return ResponseEntity.ok(service.save(entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
