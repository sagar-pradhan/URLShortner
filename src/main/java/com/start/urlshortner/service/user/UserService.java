package com.start.urlshortner.service.user;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.start.urlshortner.model.User;
import com.start.urlshortner.repository.UserRepository;
import com.start.urlshortner.request.CreateUserRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    

    @Override
    public User registerUserByUsername(CreateUserRequest request) {
        Optional<User> user = userRepository.findByUserName(request.getUserName());

        if(user.isPresent()){
            throw new IllegalArgumentException("User with username " + request.getUserName() + " already exists.");
        } else {
            User newUser = new User();
            newUser.setUserName(request.getUserName());
            newUser.setFirstname(request.getFirstName());
            newUser.setLastname(request.getLastName());
            newUser.setEmail(request.getEmail());
            newUser.setPassword(passwordEncoder.encode(request.getPassword()));
            userRepository.save(newUser);
            return newUser;
        }
    }

    
}
