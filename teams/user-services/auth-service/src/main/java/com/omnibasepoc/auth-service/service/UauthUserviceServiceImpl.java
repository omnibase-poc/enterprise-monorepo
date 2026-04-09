package com.omnibasepoc.auth-service.service;

import com.omnibasepoc.auth-service.model.UauthUservice;
import com.omnibasepoc.auth-service.repository.UauthUserviceRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UauthUserviceServiceImpl implements UauthUserviceService {

    private final UauthUserviceRepository repository;

    public UauthUserviceServiceImpl(UauthUserviceRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<UauthUservice> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<UauthUservice> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public UauthUservice save(UauthUservice entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
