package com.example.library.service;

import com.example.library.dto.ReaderRecordDto;
import com.example.library.entity.Book;
import com.example.library.entity.Client;
import com.example.library.entity.Reading;
import com.example.library.repository.ReadingRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReadingService {
    private final ReadingRepository repo;
    public ReadingService(ReadingRepository repo) { this.repo = repo; }

    public Reading create(Client client, Book book) {
        Reading r = new Reading(client, book, LocalDateTime.now());
        return repo.save(r);
    }

    public List<ReaderRecordDto> getAllReaderRecords() {
        return repo.fetchAllReaderRecords();
    }
}