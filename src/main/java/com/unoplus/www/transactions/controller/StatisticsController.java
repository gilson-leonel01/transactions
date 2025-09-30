package com.unoplus.www.transactions.controller;

import com.unoplus.www.transactions.model.dto.StatisticsDTO;
import com.unoplus.www.transactions.service.TransactionsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.DoubleSummaryStatistics;

@RestController
@RequestMapping("/estatistica")
class StatisticsController {
    private final TransactionsService transactionsService;

    public StatisticsController(TransactionsService transactionsService) {
        this.transactionsService = transactionsService;
    }

    @GetMapping
    public ResponseEntity<StatisticsDTO> getStatistics() {
        DoubleSummaryStatistics stats = transactionsService.getStatistics();
        return ResponseEntity.ok(new StatisticsDTO(stats));
    }
}
