package com.example.library.repository;

import com.example.library.dto.ReaderRecordDto;
import com.example.library.entity.Reading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ReadingRepository extends JpaRepository<Reading, Long> {
    @Query("select new com.example.library.dto.ReaderRecordDto(c.fullName, c.birthDate, b.title, b.author, b.isbn, r.takenAt) " +
            "from Reading r join r.client c join r.book b order by r.takenAt desc")
    List<ReaderRecordDto> fetchAllReaderRecords();
}