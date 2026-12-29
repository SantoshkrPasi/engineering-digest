package com.example.engineeringDigest.controller;

import com.example.engineeringDigest.entity.JournalEntity;
import com.example.engineeringDigest.entity.User;
import com.example.engineeringDigest.service.JournalService;
import com.example.engineeringDigest.service.UserService;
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

    @Autowired
    private UserService userService;

    @GetMapping("all")
    public ResponseEntity<?> getAllJournals() {
        return new ResponseEntity<>(journalService.getAllJournals(), HttpStatus.OK);
    }

    @GetMapping("{username}")
    public ResponseEntity<?> getAllJournalsOfUser(@PathVariable String username) {
        User user = userService.findByUserName(username);
        return new ResponseEntity<>(user.getJournals(), HttpStatus.OK);
    }

    @PostMapping("{username}")
    public ResponseEntity<?> createJournal(@RequestBody JournalEntity journal , @PathVariable String username) {
        User user = userService.findByUserName(username);
        if(user != null) {
            user.getJournals().add(journal);
            journalService.createJournal(journal);
            userService.createUser(user);
            return new ResponseEntity<>(journal, HttpStatus.CREATED);

        }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @GetMapping("id/{myid}")
    public ResponseEntity<JournalEntity> getById(@PathVariable ObjectId myid) {
       Optional<JournalEntity> journalEntity = journalService.getJournalById(myid);
       if (journalEntity.isPresent()) {
           return new ResponseEntity<>(journalEntity.get(), HttpStatus.OK);
       } else {
           return new ResponseEntity<>(HttpStatus.NOT_FOUND);
       }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteJournalById(@PathVariable ObjectId id) {
        //Need to delete the journal from the user's list as well
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateJournalById(@PathVariable ObjectId id, @RequestBody JournalEntity updatedJournal) {
        boolean updated = journalService.updatejournal(id, updatedJournal);
        if (updated) {
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}

