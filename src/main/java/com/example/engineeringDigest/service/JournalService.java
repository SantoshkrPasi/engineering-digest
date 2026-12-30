package com.example.engineeringDigest.service;


import com.example.engineeringDigest.entity.JournalEntity;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;
public interface JournalService {
    
    List<JournalEntity> getAllJournals();

    boolean createJournal(JournalEntity journal ,String username);

    boolean deleteJournalById(ObjectId id);

    boolean updatejournal(ObjectId id, JournalEntity updatedJournal);

    Optional<JournalEntity> getJournalById(ObjectId id);
}
