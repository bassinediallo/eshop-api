package com.eshop.eshop_api.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class BanqueService {

    private Map<Long, Long> comptes = new HashMap<>();

    public BanqueService() {
        // Données fictives pour tester
        comptes.put(770000000L, 15000L);
        comptes.put(780000000L, 50000L);
        comptes.put(790000000L, 120000L);
    }

    public long getSolde(long tel) {
        // Si le numéro n’existe pas, on renvoie 0 ou on peut lever une exception
        return comptes.getOrDefault(tel, 0L);
    }
}
