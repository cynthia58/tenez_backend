package com.tenez.service;

import com.tenez.common.exception.ResourceNotFoundException;
import com.tenez.domain.user.User;
import com.tenez.domain.workout.WorkoutRecord;
import com.tenez.domain.workout.WorkoutRecordRepository;
import com.tenez.domain.workout.WorkoutType;
import com.tenez.dto.workout.WorkoutRecordRequest;
import com.tenez.dto.workout.WorkoutRecordResponse;
import com.tenez.dto.workout.WorkoutStatsResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class WorkoutService {

    private final WorkoutRecordRepository workoutRecordRepository;
    private final UserService userService;

    @Transactional
    public WorkoutRecordResponse create(WorkoutRecordRequest request) {
        User user = userService.getCurrentUserEntity();
        WorkoutRecord record = WorkoutRecord.builder()
                .user(user)
                .type(request.getType())
                .checkInAt(request.getCheckInAt())
                .durationMinutes(request.getDurationMinutes())
                .note(request.getNote())
                .caloriesBurned(request.getCaloriesBurned())
                .build();
        return WorkoutRecordResponse.from(workoutRecordRepository.save(record));
    }

    @Transactional(readOnly = true)
    public WorkoutRecordResponse getById(Long id) {
        return WorkoutRecordResponse.from(findOwnedRecord(id));
    }

    @Transactional(readOnly = true)
    public Page<WorkoutRecordResponse> list(Pageable pageable) {
        User user = userService.getCurrentUserEntity();
        return workoutRecordRepository.findByUser_IdOrderByCheckInAtDesc(user.getId(), pageable)
                .map(WorkoutRecordResponse::from);
    }

    @Transactional(readOnly = true)
    public List<WorkoutRecordResponse> listAll() {
        User user = userService.getCurrentUserEntity();
        return workoutRecordRepository.findByUser_IdOrderByCheckInAtDesc(user.getId()).stream()
                .map(WorkoutRecordResponse::from)
                .toList();
    }

    @Transactional
    public WorkoutRecordResponse update(Long id, WorkoutRecordRequest request) {
        WorkoutRecord record = findOwnedRecord(id);
        record.setType(request.getType());
        record.setCheckInAt(request.getCheckInAt());
        record.setDurationMinutes(request.getDurationMinutes());
        record.setNote(request.getNote());
        record.setCaloriesBurned(request.getCaloriesBurned());
        return WorkoutRecordResponse.from(workoutRecordRepository.save(record));
    }

    @Transactional
    public void delete(Long id) {
        WorkoutRecord record = findOwnedRecord(id);
        workoutRecordRepository.delete(record);
    }

    @Transactional(readOnly = true)
    public WorkoutStatsResponse getStats() {
        User user = userService.getCurrentUserEntity();
        List<WorkoutRecord> records = workoutRecordRepository.findByUser_IdOrderByCheckInAtDesc(user.getId());

        Map<WorkoutType, Long> countByType = new EnumMap<>(WorkoutType.class);
        for (WorkoutType type : WorkoutType.values()) {
            countByType.put(type, 0L);
        }

        long totalDuration = 0;
        long totalCalories = 0;
        for (WorkoutRecord record : records) {
            countByType.merge(record.getType(), 1L, Long::sum);
            if (record.getDurationMinutes() != null) {
                totalDuration += record.getDurationMinutes();
            }
            if (record.getCaloriesBurned() != null) {
                totalCalories += record.getCaloriesBurned();
            }
        }

        return WorkoutStatsResponse.builder()
                .totalRecords(records.size())
                .totalDurationMinutes(totalDuration)
                .totalCaloriesBurned(totalCalories)
                .countByType(countByType)
                .build();
    }

    private WorkoutRecord findOwnedRecord(Long id) {
        User user = userService.getCurrentUserEntity();
        return workoutRecordRepository.findByIdAndUser_Id(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("打卡记录不存在"));
    }
}
