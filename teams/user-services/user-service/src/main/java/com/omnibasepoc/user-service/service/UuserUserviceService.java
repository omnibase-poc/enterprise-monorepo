package com.omnibasepoc.user-service.service;

import com.omnibasepoc.user-service.model.UuserUservice;
import java.util.List;
import java.util.Optional;

public interface UuserUserviceService {
    List<UuserUservice> findAll();
    Optional<UuserUservice> findById(String id);
    UuserUservice save(UuserUservice entity);
    void deleteById(String id);
}
