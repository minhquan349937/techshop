package com.example.techshop.service;

import com.example.techshop.domain.DTO.RegisterDTO;
import com.example.techshop.domain.Role;
import com.example.techshop.domain.User;
import com.example.techshop.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final PasswordEncoder passwordEncoder;
    private final ReviewRepository reviewRepository;


    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getAllUsersByEmail(String email) {
        return userRepository.findOneByEmail(email);
    }

    public User handleSaveUser(User user) {
        User user1 = userRepository.save(user);
        return user1;
    }

    public User getUserById(long id) {
        return userRepository.findById(id);
    }

    public void deleteAUser(long id) {
        userRepository.deleteById(id);
    }

    public Role getRoleByName(String name) {
        return roleRepository.findByName(name);
    }

    public boolean checkEmailExist(String email) {
        return userRepository.existsByEmail(email);
    }

    public User registerDTOtoUser(RegisterDTO registerDTO) {
        User user = new User();
        user.setFullName(registerDTO.getFullName());
        user.setEmail(registerDTO.getEmail());
        user.setPhone(registerDTO.getPhone());
        user.setAvatar("images/default.jpg");
        user.setPassword(registerDTO.getPassword());
        return user;
    }

    public User getUSerByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public long countProducts(){
        return productRepository.count();
    }
    public long countUsers(){
        return userRepository.count();
    }
    public long countOrders(){
        return orderRepository.count();
    }
    public long countReviews(){return reviewRepository.count();}

    public Page<User> getAllUsers(String name,String role,Pageable page) {
        if((name == null || name.isEmpty()) && (role == null || role.isEmpty())) {
            return userRepository.findAll(page);
        }

        return userRepository.findByFullNameContainingIgnoreCaseAndRoleNameContainingIgnoreCase(
                name != null ? name : "",
                role != null ? role : "",
                page);
    }

    public void changePassword(Long id,String oldPassword, String newPassword) {
        User user = this.getUserById(id);
        if (user.getPassword().equals(passwordEncoder.encode(oldPassword))) {
            user.setPassword(passwordEncoder.encode(newPassword));
            userRepository.save(user);
        }
    }


}
