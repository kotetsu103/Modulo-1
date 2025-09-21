package com.taller_modulo_1.service;

import com.taller_modulo_1.models.Role;
import com.taller_modulo_1.models.User;
import com.taller_modulo_1.repository.RoleRepository;
import com.taller_modulo_1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepository repository;

    @Autowired
    RoleRepository roleRepository;

    public User save(User user){
        user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));
        Role userRol = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() ->{
                    Role newRole = new Role();
                    newRole.setName("ROLE_ADMIN");
                    return  roleRepository.save(newRole);
                });
        user.getRoles().add(userRol);
        return this.repository.save(user);
    }
}
