package com.example.bfhl.controller;

import com.example.bfhl.dto.DataRequest;
import com.example.bfhl.dto.DataResponse;
import com.example.bfhl.service.BfhlService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class BfhlController {

    private final BfhlService service;

    public BfhlController(BfhlService service) {
        this.service = service;
    }

    @PostMapping("/bfhl")
    public ResponseEntity<DataResponse> bfhl(@Valid @RequestBody DataRequest request) {
        DataResponse resp = service.process(request);
        return ResponseEntity.ok(resp); 
    }
}