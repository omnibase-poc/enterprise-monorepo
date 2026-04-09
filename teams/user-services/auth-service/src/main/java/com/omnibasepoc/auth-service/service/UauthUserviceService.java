package com.omnibasepoc.auth-service.service;

import com.omnibasepoc.auth-service.model.UauthUservice;
import java.util.List;
import java.util.Optional;

public interface UauthUserviceService {
    List<UauthUservice> findAll();
    Optional<UauthUservice> findById(String id);
    UauthUservice save(UauthUservice entity);
    void deleteById(String id);
}
