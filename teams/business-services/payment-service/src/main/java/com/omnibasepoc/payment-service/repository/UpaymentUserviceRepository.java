package com.omnibasepoc.payment-service.repository;

import com.omnibasepoc.payment-service.model.UpaymentUservice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UpaymentUserviceRepository extends JpaRepository<UpaymentUservice, String> {
}
