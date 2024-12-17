package com.sibkm.serverapp.repository;

import com.sibkm.serverapp.entity.DetailUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailUserRepository extends JpaRepository<DetailUser, Long> {
}
