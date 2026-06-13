package re.edu.userservice.service;

import re.edu.userservice.dto.response.UserResponseDTO;

import java.util.List;

public interface IUserService {
    List<UserResponseDTO> getAllUsers();
}
