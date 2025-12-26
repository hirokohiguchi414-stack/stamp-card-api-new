package com.example.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.app.entity.Participant;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {
}
