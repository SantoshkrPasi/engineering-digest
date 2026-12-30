package com.example.engineeringDigest.service.impl;

import com.example.engineeringDigest.entity.JournalEntity;
import com.example.engineeringDigest.entity.User;
import com.example.engineeringDigest.repository.JournalRepository;
import com.example.engineeringDigest.service.JournalService;
import com.example.engineeringDigest.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalServiceImpl implements JournalService {

    @Autowired
    private JournalRepository journalRepository;

    @Autowired
    private UserService userService;


    @Override
    public List<JournalEntity> getAllJournals() {
        return journalRepository.findAll();
    }

    @Override
    @Transactional
    public boolean createJournal(JournalEntity journal ,String username) {
        User user = userService.findByUserName(username);
        if(user != null) {
            journal.setDate(LocalDateTime.now());
            journalRepository.save(journal);
            user.getJournals().add(journal);
//            user.setUsername(null);
            userService.createUser(user);
            return true;
        }
        return false;
    }
    @Override
    public boolean deleteJournalById(ObjectId id) {
        if (journalRepository.existsById(id)) {
            journalRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public boolean updatejournal(ObjectId id, JournalEntity updatedJournal) {
        Optional<JournalEntity> existing =
                journalRepository.findById(id);

        if (existing.isPresent()) {
            JournalEntity oldJournal = existing.get();
            oldJournal.setTitle(updatedJournal.getTitle());
            oldJournal.setContent(updatedJournal.getContent());
            oldJournal.setDate(updatedJournal.getDate());
            journalRepository.save(oldJournal);
            return true;
        }

        return false;
    }

    @Override
    public Optional<JournalEntity> getJournalById(ObjectId id) {
        return journalRepository.findById(id);
    }

}
