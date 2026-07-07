package com.tenez.service;

import com.tenez.common.SecurityUtils;
import com.tenez.common.exception.BusinessException;
import com.tenez.common.exception.ResourceNotFoundException;
import com.tenez.domain.user.User;
import com.tenez.domain.user.UserRepository;
import com.tenez.dto.user.UpdateUserRequest;
import com.tenez.dto.user.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public UserResponse getCurrentUser() {
        return UserResponse.from(getCurrentUserEntity());
    }

    @Transactional
    public UserResponse updateCurrentUser(UpdateUserRequest request) {
        User user = getCurrentUserEntity();

        if (StringUtils.hasText(request.getNickname())) {
            user.setNickname(request.getNickname());
        }
        if (StringUtils.hasText(request.getEmail())) {
            if (!request.getEmail().equals(user.getEmail()) && userRepository.existsByEmail(request.getEmail())) {
                throw new BusinessException("邮箱已被注册");
            }
            user.setEmail(request.getEmail());
        }

        return UserResponse.from(userRepository.save(user));
    }

    User getCurrentUserEntity() {
        String username = SecurityUtils.getCurrentUsername();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("用户不存在"));
    }
}
