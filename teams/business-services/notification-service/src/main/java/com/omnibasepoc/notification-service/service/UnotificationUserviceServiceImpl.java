package com.omnibasepoc.notification-service.service;

import com.omnibasepoc.notification-service.model.UnotificationUservice;
import com.omnibasepoc.notification-service.repository.UnotificationUserviceRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UnotificationUserviceServiceImpl implements UnotificationUserviceService {

    private final UnotificationUserviceRepository repository;

    public UnotificationUserviceServiceImpl(UnotificationUserviceRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<UnotificationUservice> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<UnotificationUservice> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public UnotificationUservice save(UnotificationUservice entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
