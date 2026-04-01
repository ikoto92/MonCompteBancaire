package controller;

import DTo.BanqueDTO;
import model.CompteBancaire;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.CompteService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comptes")
public class CompteController {

    private final CompteService compteService;

    public CompteController(CompteService compteService) {
        this.compteService = compteService;
    }

    @PostMapping
    public ResponseEntity<CompteBancaire> creerCompte(
            @RequestBody BanqueDTO.CompteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(compteService.creerCompte(request.titulaire, request.soldeInitial));
    }

    @GetMapping
    public ResponseEntity<List<CompteBancaire>> listerComptes() {
        return ResponseEntity.ok(compteService.listerComptes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompteBancaire> getCompte(@PathVariable Long id) {
        return ResponseEntity.ok(compteService.getCompte(id));
    }

    @PostMapping("/{id}/depot")
    public ResponseEntity<CompteBancaire> depot(@PathVariable Long id,
                                                @RequestBody BanqueDTO.MontantRequest request) {
        return ResponseEntity.ok(compteService.depot(id, request.montant));
    }

    @PostMapping("/{id}/retrait")
    public ResponseEntity<CompteBancaire> retrait(@PathVariable Long id,
                                                  @RequestBody BanqueDTO.MontantRequest request) {
        return ResponseEntity.ok(compteService.retrait(id, request.montant));
    }

    @PostMapping("/virement")
    public ResponseEntity<Map<String, String>> virement(
            @RequestBody BanqueDTO.VirementRequest request) {
        compteService.virement(
                request.compteSourceId, request.compteDestinationId, request.montant);
        return ResponseEntity.ok(Map.of("message", "Virement effectué avec succès."));
    }

    @GetMapping("/{id}/operations")
    public ResponseEntity<Page<model.Operation>> getOperations(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(compteService.getOperations(id, page, size));
    }
}