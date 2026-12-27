package com.example.engineeringDigest.controller;

import com.example.engineeringDigest.entity.JournalEntity;
import com.example.engineeringDigest.service.JournalService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;
@RestController
@RequestMapping("/api/journals")
public class JournalController {

    @Autowired
    private JournalService journalService;

    @GetMapping
    private ResponseEntity<?> getAllJournals() {
        return new ResponseEntity<>(journalService.getAllJournals(), HttpStatus.OK);
    }

    @PostMapping
    private ResponseEntity<?> createJournal(@RequestBody JournalEntity journal) {
        journalService.createJournal(journal);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    private ResponseEntity<JournalEntity> getById(@PathVariable ObjectId id) {
       Optional<JournalEntity> journalEntity = journalService.getJournalById(id);
       if (journalEntity.isPresent()) {
           return new ResponseEntity<>(journalEntity.get(), HttpStatus.OK);
       } else {
           return new ResponseEntity<>(HttpStatus.NOT_FOUND);
       }
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<?> deleteJournalById(@PathVariable ObjectId id) {
        boolean deleted = journalService.deleteJournalById(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    private ResponseEntity<?> updateJournalById(@PathVariable ObjectId id, @RequestBody JournalEntity updatedJournal) {
        boolean updated = journalService.updatejournal(id, updatedJournal);
        if (updated) {
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}

