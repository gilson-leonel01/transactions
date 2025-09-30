package com.unoplus.www.transactions.service;

import com.unoplus.www.transactions.model.Transaction;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.Collectors;

@Service
public class TransactionsService {
    private final Queue<Transaction> transactions = new ConcurrentLinkedQueue<>();

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void clearTransactions() {
        transactions.clear();
    }

    public DoubleSummaryStatistics getStatistics() {
        OffsetDateTime currentDate = OffsetDateTime.now();
        return transactions.stream().filter(trans -> trans.getDataHora().isAfter(currentDate.minusSeconds(60))).mapToDouble(Transaction::getValor).summaryStatistics();
    }
}
