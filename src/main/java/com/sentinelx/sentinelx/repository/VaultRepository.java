package com.sentinelx.sentinelx.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sentinelx.sentinelx.entity.Vault;

@Repository
public interface VaultRepository extends JpaRepository<Vault, Long> {

}