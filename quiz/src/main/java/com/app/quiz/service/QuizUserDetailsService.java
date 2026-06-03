package com.app.quiz.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.quiz.model.User;

@Service
public class QuizUserDetailsService  implements UserDetailsService {

    private final Map<String, User> users = new HashMap<>();
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = users.get(username);
        if(user == null){
            throw new UsernameNotFoundException("User not found!");
        }

        return org.springframework.security.core.userdetails.User.builder()
               .username(user.getUsername())
               .password(user.getPassword())
               .roles(user.getRole())
               .build();
    }

    public void registerUser(String username, String paaword, String role, String email) throws Exception{
        if(users.containsKey(username)){
            throw new Exception("User already exist!");
        }
        else{
            String encodedPassword = passwordEncoder.encode(paaword);
            users.put(username, new User(username, encodedPassword, role, email));
        }
    }

}