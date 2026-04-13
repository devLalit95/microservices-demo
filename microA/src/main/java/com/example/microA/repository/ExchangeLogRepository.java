package com.example.microA.repository;


import com.example.microA.entity.ExchangeLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExchangeLogRepository extends JpaRepository<ExchangeLog, Long> {
}