package com.tenez.controller;

import com.tenez.common.ApiResponse;
import com.tenez.dto.workout.WorkoutRecordRequest;
import com.tenez.dto.workout.WorkoutRecordResponse;
import com.tenez.dto.workout.WorkoutStatsResponse;
import com.tenez.service.WorkoutService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/workouts")
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutService workoutService;

    @PostMapping
    public ApiResponse<WorkoutRecordResponse> create(@Valid @RequestBody WorkoutRecordRequest request) {
        return ApiResponse.success("打卡成功", workoutService.create(request));
    }

    @GetMapping
    public ApiResponse<Page<WorkoutRecordResponse>> list(
            @PageableDefault(size = 20, sort = "checkInAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return ApiResponse.success(workoutService.list(pageable));
    }

    @GetMapping("/all")
    public ApiResponse<List<WorkoutRecordResponse>> listAll() {
        return ApiResponse.success(workoutService.listAll());
    }

    @GetMapping("/stats")
    public ApiResponse<WorkoutStatsResponse> stats() {
        return ApiResponse.success(workoutService.getStats());
    }

    @GetMapping("/{id}")
    public ApiResponse<WorkoutRecordResponse> getById(@PathVariable Long id) {
        return ApiResponse.success(workoutService.getById(id));
    }

    @PutMapping("/{id}")
    public ApiResponse<WorkoutRecordResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody WorkoutRecordRequest request) {
        return ApiResponse.success("更新成功", workoutService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        workoutService.delete(id);
        return ApiResponse.success("删除成功", null);
    }
}
