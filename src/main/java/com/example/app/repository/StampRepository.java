package com.example.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.app.entity.Stamp;

public interface StampRepository extends JpaRepository<Stamp, Long> {
  boolean existsByParticipant_IdAndStampNo(long participantId, int stampNo);
}
