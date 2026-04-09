package com.omnibasepoc.user-service.repository;

import com.omnibasepoc.user-service.model.UuserUservice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UuserUserviceRepository extends JpaRepository<UuserUservice, String> {
}
