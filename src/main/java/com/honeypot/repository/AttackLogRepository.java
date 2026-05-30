package com.honeypot.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.honeypot.model.AttackLog;

public interface AttackLogRepository extends MongoRepository<AttackLog, String> {

}