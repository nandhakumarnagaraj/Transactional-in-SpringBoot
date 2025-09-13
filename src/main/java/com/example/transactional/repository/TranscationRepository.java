package com.example.transactional.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.transactional.entity.UserTransaction;

@Repository
public interface TranscationRepository extends JpaRepository<UserTransaction, Integer> {

}
