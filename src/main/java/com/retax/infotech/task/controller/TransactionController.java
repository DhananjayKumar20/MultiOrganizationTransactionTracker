package com.retax.infotech.task.controller;

import com.retax.infotech.task.entity.Transaction;
import com.retax.infotech.task.entity.Organization;
import com.retax.infotech.task.repository.TransactionRepository;
import com.retax.infotech.task.repository.OrganizationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionRepository txRepo;
    private final OrganizationRepository orgRepo;

    public TransactionController(TransactionRepository txRepo, OrganizationRepository orgRepo) {
        this.txRepo = txRepo;
        this.orgRepo = orgRepo;
    }

    @PostMapping("/{orgId}")
    public Transaction createTransaction(@PathVariable Long orgId, @RequestBody Transaction tx) {
        Organization org = orgRepo.findById(orgId).orElseThrow();
        tx.setOrganization(org);
        return txRepo.save(tx);
    }

    @GetMapping("/{orgId}")
    public List<Transaction> getByOrganization(@PathVariable Long orgId) {
        return txRepo.findByOrganizationId(orgId);
    }
}
