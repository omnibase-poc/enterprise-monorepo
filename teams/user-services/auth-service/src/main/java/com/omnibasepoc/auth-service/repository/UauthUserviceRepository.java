package com.omnibasepoc.auth-service.repository;

import com.omnibasepoc.auth-service.model.UauthUservice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UauthUserviceRepository extends JpaRepository<UauthUservice, String> {
}
