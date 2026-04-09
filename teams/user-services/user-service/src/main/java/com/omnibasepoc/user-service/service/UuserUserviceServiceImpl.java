package com.omnibasepoc.user-service.service;

import com.omnibasepoc.user-service.model.UuserUservice;
import com.omnibasepoc.user-service.repository.UuserUserviceRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UuserUserviceServiceImpl implements UuserUserviceService {

    private final UuserUserviceRepository repository;

    public UuserUserviceServiceImpl(UuserUserviceRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<UuserUservice> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<UuserUservice> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public UuserUservice save(UuserUservice entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
