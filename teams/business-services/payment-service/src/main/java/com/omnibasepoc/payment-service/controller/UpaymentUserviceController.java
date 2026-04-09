package com.omnibasepoc.payment-service.controller;

import com.omnibasepoc.payment-service.model.UpaymentUservice;
import com.omnibasepoc.payment-service.service.UpaymentUserviceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/payment-services")
public class UpaymentUserviceController {

    private final UpaymentUserviceService service;

    public UpaymentUserviceController(UpaymentUserviceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<UpaymentUservice>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UpaymentUservice> getById(@PathVariable String id) {
        return service.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UpaymentUservice> create(@RequestBody UpaymentUservice entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpaymentUservice> update(@PathVariable String id, @RequestBody UpaymentUservice entity) {
        entity.setId(id);
        return ResponseEntity.ok(service.save(entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
