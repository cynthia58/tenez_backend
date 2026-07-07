package com.tenez.dto.workout;

import com.tenez.domain.workout.WorkoutType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class WorkoutRecordRequest {

    @NotNull(message = "运动类型不能为空")
    private WorkoutType type;

    @NotNull(message = "打卡时间不能为空")
    private Instant checkInAt;

    @Min(value = 1, message = "时长至少 1 分钟")
    @Max(value = 1440, message = "时长最多 1440 分钟")
    private Integer durationMinutes;

    @Size(max = 500, message = "备注最多 500 个字符")
    private String note;

    @Min(value = 0, message = "消耗卡路里不能为负数")
    @Max(value = 10000, message = "消耗卡路里最多 10000")
    private Integer caloriesBurned;
}
