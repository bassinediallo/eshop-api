package com.eshop.eshop_api.controller;

import com.eshop.eshop_api.model.Commande;
import com.eshop.eshop_api.repository.CommandeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/commandes")
public class CommandeController {

    private final CommandeRepository commandeRepository;

    public CommandeController(CommandeRepository commandeRepository) {
        this.commandeRepository = commandeRepository;
    }

    // ✅ GET all commandes
    @GetMapping
    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }

    // ✅ GET commande by ID
    @GetMapping("/{id}")
    public ResponseEntity<Commande> getCommandeById(@PathVariable Long id) {
        Optional<Commande> commande = commandeRepository.findById(id);
        return commande.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ POST new commande
    @PostMapping
    public Commande createCommande(@RequestBody Commande commande) {
        return commandeRepository.save(commande);
    }

    // ✅ PUT update commande
    @PutMapping("/{id}")
    public ResponseEntity<Commande> updateCommande(@PathVariable Long id, @RequestBody Commande updatedCommande) {
        return commandeRepository.findById(id)
                .map(commande -> {
                    commande.setQuantite(updatedCommande.getQuantite());
                    commande.setProduit(updatedCommande.getProduit());
                    commande.setUser(updatedCommande.getUser());
                    commande.setDate(updatedCommande.getDate());
                    commande.setMontant(updatedCommande.getMontant());
                    return ResponseEntity.ok(commandeRepository.save(commande));
                }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ DELETE commande
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCommande(@PathVariable Long id) {
        return commandeRepository.findById(id)
                .map(commande -> {
                    commandeRepository.delete(commande);
                    return ResponseEntity.noContent().<Void>build();
                }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
