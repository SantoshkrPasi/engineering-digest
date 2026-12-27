package com.example.engineeringDigest.service.impl;

import com.example.engineeringDigest.entity.JournalEntity;
import com.example.engineeringDigest.repository.JournalRepository;
import com.example.engineeringDigest.service.JournalService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalServiceImpl implements JournalService {

    @Autowired
    private JournalRepository journalRepository;


    @Override
    public List<JournalEntity> getAllJournals() {
        return journalRepository.findAll();
    }

    @Override
    public boolean createJournal(JournalEntity journal) {
        journal.setDate(LocalDateTime.now());
        journalRepository.save(journal);
        return true;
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
