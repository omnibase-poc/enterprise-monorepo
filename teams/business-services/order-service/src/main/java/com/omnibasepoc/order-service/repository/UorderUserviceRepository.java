package com.omnibasepoc.order-service.repository;

import com.omnibasepoc.order-service.model.UorderUservice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UorderUserviceRepository extends JpaRepository<UorderUservice, String> {
}
