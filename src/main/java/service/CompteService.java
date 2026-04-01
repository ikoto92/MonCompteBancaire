package service;

import model.CompteBancaire;
import model.Operation;
import model.TypeOperation;
import repository.CompteRepository;
import repository.OperationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class CompteService {

    private final CompteRepository compteRepository;
    private final OperationRepository operationRepository;

    public CompteService(CompteRepository compteRepository,
                         OperationRepository operationRepository) {
        this.compteRepository = compteRepository;
        this.operationRepository = operationRepository;
    }

    public CompteBancaire creerCompte(String titulaire, BigDecimal soldeInitial) {
        return compteRepository.save(new CompteBancaire(titulaire, soldeInitial));
    }

    @Transactional(readOnly = true)
    public List<CompteBancaire> listerComptes() {
        return compteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public CompteBancaire getCompte(Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Compte introuvable : " + id));
    }

    public CompteBancaire depot(Long id, BigDecimal montant) {
        CompteBancaire compte = getCompte(id);
        compte.setSolde(compte.getSolde().add(montant));
        compteRepository.save(compte);
        // ✅ Sauvegarder l'opération
        operationRepository.save(new Operation(
                LocalDateTime.now(), TypeOperation.DEPOT, montant, compte
        ));
        return compte;
    }

    public CompteBancaire retrait(Long id, BigDecimal montant) {
        CompteBancaire compte = getCompte(id);
        if (compte.getSolde().compareTo(montant) < 0)
            throw new RuntimeException("Solde insuffisant.");
        compte.setSolde(compte.getSolde().subtract(montant));
        compteRepository.save(compte);
        // ✅ Sauvegarder l'opération
        operationRepository.save(new Operation(
                LocalDateTime.now(), TypeOperation.RETRAIT, montant, compte
        ));
        return compte;
    }

    public void virement(Long sourceId, Long destinationId, BigDecimal montant) {
        if (sourceId.equals(destinationId))
            throw new RuntimeException("Les deux comptes ne peuvent pas être identiques.");
        CompteBancaire source = getCompte(sourceId);
        CompteBancaire destination = getCompte(destinationId);
        if (source.getSolde().compareTo(montant) < 0)
            throw new RuntimeException("Solde insuffisant.");
        source.setSolde(source.getSolde().subtract(montant));
        destination.setSolde(destination.getSolde().add(montant));
        compteRepository.save(source);
        compteRepository.save(destination);

        operationRepository.save(new Operation(
                LocalDateTime.now(), TypeOperation.VIREMENT_EMIS, montant, source
        ));
        operationRepository.save(new Operation(
                LocalDateTime.now(), TypeOperation.VIREMENT_RECU, montant, destination
        ));
    }

    @Transactional(readOnly = true)
    public Page<Operation> getOperations(Long compteId, int page, int size) {
        getCompte(compteId); // vérifie que le compte existe → 404 si non
        return operationRepository.findByCompteId(compteId, PageRequest.of(page, size));
    }
}