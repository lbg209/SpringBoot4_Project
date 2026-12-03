package com.inspire7.myspringbootproject4.controller;

import com.inspire7.myspringbootproject4.entity.UserEntity;
import com.inspire7.myspringbootproject4.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // 사용자 목록
    @GetMapping("/users/index")
    public ModelAndView userList() {
        List<UserEntity> userEntityList = userRepository.findAll();

        return new ModelAndView("index", "users", userEntityList);
    }

    // 사용자 등록 폼
    @GetMapping("/users/signup")
    public String showSignUpForm(@ModelAttribute("userForm") UserEntity user) {
        return "add-user";
    }

    // 사용자 등록 처리
    @PostMapping("/users/adduser")
    public String signUpUser(@Valid @ModelAttribute("userForm") UserEntity user,
                             BindingResult bindingResult, Model model) {
        // 입력항목 검증 오류가 있다면 add-user로 이동
        if (bindingResult.hasErrors()) {
            return "add-user";
        }

        userRepository.save(user);

        return "redirect:/users/index";
    }

    // 사용자 수정 폼
    @GetMapping("/users/edit/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid user Id" + id));

        model.addAttribute("userForm", user);

        return "update-user";
    }

    // 사용자 수정 처리
    @PostMapping("/user/update/{id}")
    public String updateUser(@PathVariable Long id,
                             @Valid @ModelAttribute("userForm") UserEntity user,
                             BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            user.setId(id);
            return "update-user";
        }
        
        userRepository.save(user);

        return "redirect:/users/index";
    }

    @GetMapping("/thymeleaf")
    public String leaf(Model model) {
        model.addAttribute("name", "스프링");
        model.addAttribute("today", LocalDateTime.now());
        return "leaf";
    }
}