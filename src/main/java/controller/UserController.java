package controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import entity.UserInfo;
import repository.UserInfoRepository;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserInfoRepository repo;
    private final PasswordEncoder encoder;

    public UserController(UserInfoRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @PostMapping
    public ResponseEntity<UserInfo> create(@RequestBody CreateUserRequest req) {
        String role = req.getRole();
        if (role == null) role = "ROLE_USER";
        if (!role.startsWith("ROLE_")) role = "ROLE_" + role;
        UserInfo u = UserInfo.builder().username(req.getUsername()).password(encoder.encode(req.getPassword())).role(role).build();
        UserInfo saved = repo.save(u);
        return ResponseEntity.ok(saved);
    }
}
