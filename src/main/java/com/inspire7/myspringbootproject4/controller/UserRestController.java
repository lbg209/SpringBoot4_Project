package com.inspire7.myspringbootproject4.controller;

import com.inspire7.myspringbootproject4.entity.UserEntity;
import com.inspire7.myspringbootproject4.exception.BusinessException;
import com.inspire7.myspringbootproject4.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserRestController {

    private final UserRepository userRepository;

    public UserRestController(UserRepository userRepository) {
        System.out.println("UserRepository 구현클래스명 = " + userRepository.getClass().getName());
        this.userRepository = userRepository;
    }

    @PostMapping
    public UserEntity create(@RequestBody UserEntity user) {
        UserEntity saveedUser = userRepository.save(user);

        return saveedUser;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public List<UserEntity> getUsers() {
        List<UserEntity> userEntityList = userRepository.findAll();

        return userEntityList;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public UserEntity getUserById(@PathVariable Long id) {
        Optional<UserEntity> optionalUser = userRepository.findById(id);

        UserEntity user = getOrElseThrow(optionalUser);

        return user;
    }

    @GetMapping("/{email}/")
    public UserEntity getUserByEmail(@PathVariable String email) {
        Optional<UserEntity> findUser = userRepository.findByEmail(email);
        UserEntity user = getOrElseThrow(findUser);

        return user;
    }

    @PatchMapping("/{email}/")
    public UserEntity updateUser(@PathVariable String email, @RequestBody UserEntity user) {
        Optional<UserEntity> updateUser = userRepository.findByEmail(email);
        UserEntity findUser = getOrElseThrow(updateUser);

        findUser.setName(user.getName());

        return userRepository.save(findUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        UserEntity user = getOrElseThrow(userRepository.findById(id));

        userRepository.delete(user);

        return ResponseEntity.ok().build();

    }

    private static UserEntity getOrElseThrow(Optional<UserEntity> optionalUser) {
        return optionalUser.orElseThrow(() -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
    }

    //인증없이 접근할 수 있는 메서드
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome this endpoint is not secure";
    }
}
