package com.eshop.eshop_api.repository;

import com.eshop.eshop_api.model.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandeRepository extends JpaRepository<Commande, Long> {}

