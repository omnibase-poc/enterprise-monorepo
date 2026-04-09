package com.omnibasepoc.order-service.service;

import com.omnibasepoc.order-service.model.UorderUservice;
import java.util.List;
import java.util.Optional;

public interface UorderUserviceService {
    List<UorderUservice> findAll();
    Optional<UorderUservice> findById(String id);
    UorderUservice save(UorderUservice entity);
    void deleteById(String id);
}
