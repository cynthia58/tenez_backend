package com.tenez.dto.workout;

import com.tenez.domain.workout.WorkoutType;
import lombok.Builder;
import lombok.Getter;

import java.util.Map;

@Getter
@Builder
public class WorkoutStatsResponse {

    private long totalRecords;
    private long totalDurationMinutes;
    private long totalCaloriesBurned;
    private Map<WorkoutType, Long> countByType;
}
