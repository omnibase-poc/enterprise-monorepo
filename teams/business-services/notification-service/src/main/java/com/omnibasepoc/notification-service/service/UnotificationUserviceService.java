package com.omnibasepoc.notification-service.service;

import com.omnibasepoc.notification-service.model.UnotificationUservice;
import java.util.List;
import java.util.Optional;

public interface UnotificationUserviceService {
    List<UnotificationUservice> findAll();
    Optional<UnotificationUservice> findById(String id);
    UnotificationUservice save(UnotificationUservice entity);
    void deleteById(String id);
}
