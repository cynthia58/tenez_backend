package com.tenez.domain.workout;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkoutRecordRepository extends JpaRepository<WorkoutRecord, Long> {

    List<WorkoutRecord> findByUser_IdOrderByCheckInAtDesc(Long userId);

    Page<WorkoutRecord> findByUser_IdOrderByCheckInAtDesc(Long userId, Pageable pageable);

    Optional<WorkoutRecord> findByIdAndUser_Id(Long id, Long userId);
}
