package renan.modeloprojetofinal.users.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import renan.modeloprojetofinal.users.repositories.UserRepository;
import renan.modeloprojetofinal.users.services.UserMapper.UserMapper;
import renan.modeloprojetofinal.users.dto.UserCreateDTO;
import renan.modeloprojetofinal.users.dto.UserResponseDTO;
import renan.modeloprojetofinal.users.entities.User;

@Service
@RequiredArgsConstructor
public class UserCreateService {

    private final UserRepository userRepository;

    public UserResponseDTO createUser(UserCreateDTO dto) {
        User user = UserMapper.toEntity(dto);
        return UserMapper.toResponseDTO(userRepository.save(user));
    }
}
