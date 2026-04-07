package com.fdev4.studybed.domains.user.controller;

import org.springframework.web.bind.annotation.RestController;

import com.fdev4.studybed.domains.user.User;
import com.fdev4.studybed.domains.user.dto.SignupDtoIn;
import com.fdev4.studybed.domains.user.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@Slf4j
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    // POST Method: 사용자 회원가입(=생성)
    @PostMapping("/signup")
    public String signup(@RequestBody SignupDtoIn request) {
        log.debug("컨트롤러 안에는 들어왔어 input: {}", request);
        return userService.signup(request);
    }

    // CRUD 예제
    // GET Method: 모든 사용자 조회
    @GetMapping(path = "/users")
    public List<User> ListAllUsers() {
        log.debug("컨트롤러 안에는 들어왔어 input: {}");
        // JpaRepository를 구현한 Service Class의 JpaRepository객체.findAll() Method 활용.
        List<User> users = userService.getAllUsers();
        return users;
    }

    // GET /users/{id} : 특정 사용자 조회
    @GetMapping(path = "/users/{id}")
    public Optional<User> GetUserById(@PathVariable UUID id) {
        Optional<User> user = userService.getUser(id);
        return user;
    }

    // PUT /users/{id} : 사용자 정보 업데이트
    @PutMapping(path = "/users/{id}")
    public User UpdateUserById(@PathVariable int id, @RequestBody User user) {
        userService.updateUser(user);
        return user;
    }

    // DELETE /users/{id} : 특정 사용자 삭제
    @DeleteMapping(path = "/users/{id}")
    public void DeleteUserById(@PathVariable UUID id) {
        userService.deleteUser(id);
    }
}
