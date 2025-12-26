package com.example.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.app.service.StampService;

@RestController
@RequestMapping("/stamps")
public class StampController {

  private final StampService stampService;

  public StampController(StampService stampService) {
    this.stampService = stampService;
  }

  @PostMapping
  public ResponseEntity<String> addStamp(@RequestParam long participantId,
                                         @RequestParam int stampNo) {
    return ResponseEntity.ok(stampService.addStamp(participantId, stampNo));
  }
}
