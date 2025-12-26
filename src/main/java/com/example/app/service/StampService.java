package com.example.app.service;

import org.springframework.stereotype.Service;

@Service
public class StampService {
  public String addStamp(long participantId, int stampNo) {
    return "participantId=" + participantId + ", stampNo=" + stampNo;
  }
}
