package com.omnibasepoc.payment-service.service;

import com.omnibasepoc.payment-service.model.UpaymentUservice;
import com.omnibasepoc.payment-service.repository.UpaymentUserviceRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UpaymentUserviceServiceImpl implements UpaymentUserviceService {

    private final UpaymentUserviceRepository repository;

    public UpaymentUserviceServiceImpl(UpaymentUserviceRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<UpaymentUservice> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<UpaymentUservice> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public UpaymentUservice save(UpaymentUservice entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
