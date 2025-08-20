package com.eshop.eshop_api.repository;

import com.eshop.eshop_api.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long> {}
