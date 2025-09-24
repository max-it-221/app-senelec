package com.e221.max_it.app_senelec.controllers;

import com.e221.max_it.app_senelec.dto.request.AchatRequestDTO;
import com.e221.max_it.app_senelec.entities.Achat;
import com.e221.max_it.app_senelec.services.AchatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/achats")
@RequiredArgsConstructor
public class AchatController {

    private final AchatService achatService;

    @PostMapping
    public ResponseEntity<Achat> effectuerAchat(@RequestBody AchatRequestDTO request) {
        Achat achat = achatService.createAchat(request);
        return ResponseEntity.ok(achat);
    }
}

