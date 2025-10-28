package com.example.library.controller;

import com.example.library.dto.ReaderRecordDto;
import com.example.library.service.ReadingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ReaderRestController {
    private final ReadingService readingService;
    public ReaderRestController(ReadingService readingService) { this.readingService = readingService; }

    @GetMapping("/readers")
    public List<ReaderRecordDto> getReaders() {
        return readingService.getAllReaderRecords();
    }
}