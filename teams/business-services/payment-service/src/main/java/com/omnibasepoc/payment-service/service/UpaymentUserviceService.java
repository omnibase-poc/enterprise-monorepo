package com.omnibasepoc.payment-service.service;

import com.omnibasepoc.payment-service.model.UpaymentUservice;
import java.util.List;
import java.util.Optional;

public interface UpaymentUserviceService {
    List<UpaymentUservice> findAll();
    Optional<UpaymentUservice> findById(String id);
    UpaymentUservice save(UpaymentUservice entity);
    void deleteById(String id);
}
