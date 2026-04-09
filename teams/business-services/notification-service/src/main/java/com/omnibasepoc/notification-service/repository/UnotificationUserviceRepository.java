package com.omnibasepoc.notification-service.repository;

import com.omnibasepoc.notification-service.model.UnotificationUservice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnotificationUserviceRepository extends JpaRepository<UnotificationUservice, String> {
}
