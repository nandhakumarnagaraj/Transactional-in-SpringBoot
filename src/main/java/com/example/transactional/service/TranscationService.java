package com.example.transactional.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.transactional.entity.User;
import com.example.transactional.entity.UserTransaction;
import com.example.transactional.repository.TranscationRepository;
import com.example.transactional.repository.UserRepository;

import java.sql.Timestamp;

@Service
public class TranscationService implements ITranscationService {

    @Autowired
    private TranscationRepository transcationRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional
    public UserTransaction Create(int senderId, int receiverId, double amount) {

        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new RuntimeException("Sender not found"));
        User receiver = userRepository.findById(receiverId)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        if (amount <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }

        if (sender.getAmount() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        // Deduct & add amount
        sender.setAmount(sender.getAmount() - amount);
        receiver.setAmount(receiver.getAmount() + amount);

        userRepository.save(sender);
        userRepository.save(receiver);

        // Create transaction record
        UserTransaction tx = new UserTransaction();
        tx.setName("Transfer from " + sender.getName() + " to " + receiver.getName());
        tx.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        tx.setFromUser(sender);
        tx.setToUser(receiver);
        tx.setAmount(amount);

        return transcationRepository.save(tx);
    }

    @Override
    public UserTransaction Get(int id) {
        return transcationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }
}
