package controller;

import lombok.Data;

@Data
public class CreateUserRequest {
    private String username;
    private String password;
    private String role; // ROLE_ADMIN or ROLE_USER (or ADMIN/USER will be normalized)
}
