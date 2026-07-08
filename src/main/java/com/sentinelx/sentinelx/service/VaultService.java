package com.sentinelx.sentinelx.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sentinelx.sentinelx.entity.Vault;
import com.sentinelx.sentinelx.repository.VaultRepository;
import com.sentinelx.sentinelx.security.CryptoService;
import com.sentinelx.sentinelx.security.EncryptionResult;

@Service
public class VaultService {

    @Autowired
    private VaultRepository repository;

    public Vault save(Vault vault) {

        EncryptionResult result =
                CryptoService.encrypt(vault.getPassword());

        vault.setPassword(result.getCipherText());

        vault.setIv(result.getIv());

        return repository.save(vault);
    }

    public List<Vault> getAll() {

        return repository.findAll();
    }

    public Vault getById(Long id) {

        return repository.findById(id).orElse(null);
    }

    public String decryptPassword(Vault vault) {

        return CryptoService.decrypt(
                vault.getIv(),
                vault.getPassword());
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
    public void update(Vault vault){

        Vault existing = repository.findById(vault.getId()).orElse(null);

        if(existing != null){

            existing.setWebsite(vault.getWebsite());

            existing.setUsername(vault.getUsername());

            EncryptionResult result =
                    CryptoService.encrypt(vault.getPassword());

            existing.setPassword(result.getCipherText());

            existing.setIv(result.getIv());

            repository.save(existing);
        }
    }
  
    }
