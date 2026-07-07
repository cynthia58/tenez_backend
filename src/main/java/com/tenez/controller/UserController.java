package com.tenez.controller;

import com.tenez.common.ApiResponse;
import com.tenez.dto.user.UpdateUserRequest;
import com.tenez.dto.user.UserResponse;
import com.tenez.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ApiResponse<UserResponse> getCurrentUser() {
        return ApiResponse.success(userService.getCurrentUser());
    }

    @PutMapping("/me")
    public ApiResponse<UserResponse> updateCurrentUser(@Valid @RequestBody UpdateUserRequest request) {
        return ApiResponse.success("更新成功", userService.updateCurrentUser(request));
    }
}
