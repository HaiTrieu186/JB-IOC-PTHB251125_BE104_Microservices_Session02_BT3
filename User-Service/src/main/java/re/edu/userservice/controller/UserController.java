package re.edu.userservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import re.edu.userservice.dto.response.ApiResponse;
import re.edu.userservice.dto.response.UserResponseDTO;
import re.edu.userservice.service.IUserService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final IUserService userService;

    @GetMapping
    public ApiResponse<List<UserResponseDTO>> getUsers() {
        return ApiResponse.success("Lấy danh sách User thành công từ user_db", userService.getAllUsers());
    }
}