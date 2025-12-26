package com.example.app.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "stamps",
       uniqueConstraints = @UniqueConstraint(name = "uq_participant_stamp", columnNames = {"participant_id","stamp_no"}))
public class Stamp {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "participant_id", nullable = false)
  private Participant participant;

  @Column(name = "stamp_no", nullable = false)
  private int stampNo;

  @Column(name = "stamped_at", nullable = false)
  private LocalDateTime stampedAt;

  public Stamp() {}

  public Stamp(Participant participant, int stampNo) {
    this.participant = participant;
    this.stampNo = stampNo;
  }

  @PrePersist
  public void prePersist() {
    if (stampedAt == null) stampedAt = LocalDateTime.now();
  }

  public Long getId() { return id; }
  public Participant getParticipant() { return participant; }
  public int getStampNo() { return stampNo; }
  public LocalDateTime getStampedAt() { return stampedAt; }

  public void setId(Long id) { this.id = id; }
  public void setParticipant(Participant participant) { this.participant = participant; }
  public void setStampNo(int stampNo) { this.stampNo = stampNo; }
  public void setStampedAt(LocalDateTime stampedAt) { this.stampedAt = stampedAt; }
}
