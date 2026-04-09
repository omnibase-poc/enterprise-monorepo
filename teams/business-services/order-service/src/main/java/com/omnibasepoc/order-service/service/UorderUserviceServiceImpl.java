package com.omnibasepoc.order-service.service;

import com.omnibasepoc.order-service.model.UorderUservice;
import com.omnibasepoc.order-service.repository.UorderUserviceRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UorderUserviceServiceImpl implements UorderUserviceService {

    private final UorderUserviceRepository repository;

    public UorderUserviceServiceImpl(UorderUserviceRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<UorderUservice> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<UorderUservice> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public UorderUservice save(UorderUservice entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
