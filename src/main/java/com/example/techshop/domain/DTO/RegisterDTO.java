package com.example.techshop.domain.DTO;

import com.example.techshop.service.validator.RegisterChecked;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@RegisterChecked
@Getter
@Setter
public class RegisterDTO {
    @Size(min=3, message =  "First name phải có tối thiểu 2 ký tự")
    private String fullName;

    @Email(message = "Email không hợp lệ", regexp = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$")
    private String email;

    @Size(min = 10)
    private String phone;

    private String password;

    @Size(min=3, message =  "Password phải có tối thiểu 3 ký tự")
    private String confirmPassword;
}
