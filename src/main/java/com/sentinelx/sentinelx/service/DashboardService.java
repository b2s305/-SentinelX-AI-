package com.sentinelx.sentinelx.service;
import java.util.HashMap;
import java.util.Map;
import com.sentinelx.sentinelx.security.PasswordAnalyzer;
import com.sentinelx.sentinelx.security.CryptoService;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sentinelx.sentinelx.entity.Vault;
import com.sentinelx.sentinelx.repository.VaultRepository;

@Service
public class DashboardService {

    @Autowired
    VaultRepository repository;

    public long totalPasswords() {
        return repository.count();
    }

    public List<Vault> recentPasswords() {
        return repository.findAll();
    }

    public long weakPasswords() {

        return repository.findAll()
                .stream()
                .filter(v -> v.getPassword().length() < 20)
                .count();
    }

    public long strongPasswords() {

        return totalPasswords() - weakPasswords();
    }

    public long highRiskPasswords() {

        return weakPasswords();
    }
    public Map<Long,String> passwordStrength(){

        Map<Long,String> map=new HashMap<>();

        for(Vault v:repository.findAll()){

            String pass=
                    CryptoService.decrypt(
                            v.getIv(),
                            v.getPassword());

            int score=
                    PasswordAnalyzer.score(pass);

            map.put(v.getId(),
                    PasswordAnalyzer.strength(score));
        }

        return map;

    }

}