package com.service;

import com.models.ROLE;
import com.models.dto.UserDto;
import com.models.entity.User;
import com.repositories.IUserRepository;
import com.security.principal.MyUserDetails;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails;

@Service
@RequiredArgsConstructor
public class UserService {

    private final IUserRepository userRepository;

    private final PasswordEncoder passwordEncoder;


    public User register(UserDto userDto){
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setRole(ROLE.valueOf(userDto.getRole().name().toUpperCase()));
        try{
            return userRepository.save(user);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public void logout(HttpSession session){
        session.removeAttribute("user");
    }
public User findUserByUsername(String username){
        return userRepository.findByUsername(username).orElse(null);
}
}
