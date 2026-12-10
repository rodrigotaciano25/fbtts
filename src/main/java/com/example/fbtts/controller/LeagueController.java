package com.example.fbtts.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import java.io.IOException;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

@RestController
public class LeagueController {

    @org.springframework.beans.factory.annotation.Value("${fbtts.data-dir}")
    private String dataDir;

    @GetMapping("/leagues")
    public ResponseEntity<String> getLeagues() throws IOException {

        java.nio.file.Path filePath = java.nio.file.Paths.get(dataDir, "leagues.json");

        File file = filePath.toFile();
        byte[] jsonData = Files.readAllBytes(file.toPath());
        String data = new String(jsonData, StandardCharsets.UTF_8);

        return ResponseEntity.ok(data);
    }

    @GetMapping("/leaguedetailed")
    public ResponseEntity<String> getLeagueDetailed() throws IOException {
        java.nio.file.Path filePath = java.nio.file.Paths.get(dataDir, "bundesliga1.json");

        File file = filePath.toFile();
        byte[] jsonData = Files.readAllBytes(file.toPath());
        String data = new String(jsonData, StandardCharsets.UTF_8);

        return ResponseEntity.ok(data);
    }
}
