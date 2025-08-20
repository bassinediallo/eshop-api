package com.eshop.eshop_api.controller;



import com.eshop.eshop_api.model.Produit;
import com.eshop.eshop_api.repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/produits")
public class ProduitController {

    @Autowired
    private ProduitRepository produitRepository;

    @GetMapping
    public CollectionModel<EntityModel<Produit>> all() {
        List<EntityModel<Produit>> produits = produitRepository.findAll().stream()
                .map(produit -> EntityModel.of(produit,
                        linkTo(methodOn(ProduitController.class).one(produit.getId())).withSelfRel()))
                .collect(Collectors.toList());
        return CollectionModel.of(produits, linkTo(methodOn(ProduitController.class).all()).withSelfRel());
    }

    @GetMapping("/{id}")
    public EntityModel<Produit> one(@PathVariable Long id) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));
        return EntityModel.of(produit,
                linkTo(methodOn(ProduitController.class).one(id)).withSelfRel(),
                linkTo(methodOn(ProduitController.class).all()).withRel("produits"));
    }

    @PostMapping
    public Produit create(@RequestBody Produit produit) {
        return produitRepository.save(produit);
    }

    @PutMapping("/{id}")
    public Produit update(@RequestBody Produit newProduit, @PathVariable Long id) {
        return produitRepository.findById(id)
                .map(produit -> {
                    produit.setNom(newProduit.getNom());
                    produit.setPrix(newProduit.getPrix());
                    produit.setCategorie(newProduit.getCategorie());
                    return produitRepository.save(produit);
                }).orElseThrow(() -> new RuntimeException("Produit introuvable"));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        produitRepository.deleteById(id);
    }
}

