package com.tenez.dto.workout;

import com.tenez.domain.workout.WorkoutRecord;
import com.tenez.domain.workout.WorkoutType;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;

@Getter
@Builder
public class WorkoutRecordResponse {

    private Long id;
    private WorkoutType type;
    private Instant checkInAt;
    private Integer durationMinutes;
    private String note;
    private Integer caloriesBurned;
    private Instant createdAt;
    private Instant updatedAt;

    public static WorkoutRecordResponse from(WorkoutRecord record) {
        return WorkoutRecordResponse.builder()
                .id(record.getId())
                .type(record.getType())
                .checkInAt(record.getCheckInAt())
                .durationMinutes(record.getDurationMinutes())
                .note(record.getNote())
                .caloriesBurned(record.getCaloriesBurned())
                .createdAt(record.getCreatedAt())
                .updatedAt(record.getUpdatedAt())
                .build();
    }
}
