package ma.project.grpc.services;

import ma.project.grpc.entities.Compte;
import ma.project.grpc.repositories.CompteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service layer for managing bank account operations
 * Provides business logic for account management and statistics
 */
@Service
@Transactional
public class CompteService {
    
    private static final Logger logger = LoggerFactory.getLogger(CompteService.class);
    private final CompteRepository compteRepository;

    public CompteService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
        logger.info("CompteService initialized");
    }

    /**
     * Retrieves all accounts from the database
     * @return List of all bank accounts
     */
    public List<Compte> findAllComptes() {
        logger.debug("Fetching all accounts from database");
        return compteRepository.findAll();
    }

    /**
     * Finds a specific account by its unique identifier
     * @param id The account ID to search for
     * @return The account if found, null otherwise
     */
    public Compte findCompteById(String id) {
        logger.debug("Searching for account with ID: {}", id);
        return compteRepository.findById(id).orElse(null);
    }

    /**
     * Saves a new account or updates an existing one
     * @param compte The account to save
     * @return The saved account with generated ID if new
     */
    public Compte saveCompte(Compte compte) {
        logger.debug("Saving account to database");
        Compte savedCompte = compteRepository.save(compte);
        logger.info("Account saved successfully with ID: {}", savedCompte.getId());
        return savedCompte;
    }

    /**
     * Calculates comprehensive statistics for all account balances
     * Includes total count, sum, and average of all balances
     * @return SoldeStats object containing statistical information
     */
    public ma.project.grpc.stubs.SoldeStats getSoldeStats() {
        logger.debug("Calculating balance statistics");
        
        int totalAccounts = (int) compteRepository.count();
        float totalBalance = compteRepository.getSumSolde();
        float averageBalance = totalAccounts > 0 ? totalBalance / totalAccounts : 0;

        logger.info("Statistics - Total Accounts: {}, Total Balance: {}, Average: {}", 
                totalAccounts, totalBalance, averageBalance);

        return ma.project.grpc.stubs.SoldeStats.newBuilder()
                .setCount(totalAccounts)
                .setSum(totalBalance)
                .setAverage(averageBalance)
                .build();
    }
}