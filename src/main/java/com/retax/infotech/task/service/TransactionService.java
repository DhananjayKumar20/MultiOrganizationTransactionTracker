package com.retax.infotech.task.service;

import com.retax.infotech.task.entity.Transaction;
import com.retax.infotech.task.entity.Organization;
import com.retax.infotech.task.repository.TransactionRepository;
import com.retax.infotech.task.repository.OrganizationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository txRepo;
    private final OrganizationRepository orgRepo;

    public TransactionService(TransactionRepository txRepo, OrganizationRepository orgRepo) {
        this.txRepo = txRepo;
        this.orgRepo = orgRepo;
    }

    // Create transaction under given organization
    public Transaction createTransaction(Long orgId, Transaction tx) {
        Organization org = orgRepo.findById(orgId)
                .orElseThrow(() -> new RuntimeException("Organization not found with id: " + orgId));

        tx.setOrganization(org);
        return txRepo.save(tx);
    }

    // Get all transactions for a given organization
    public List<Transaction> getByOrganization(Long orgId) {
        return txRepo.findByOrganizationId(orgId);
    }
}
