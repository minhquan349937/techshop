package com.example.techshop.controller.employee;

import com.example.techshop.domain.User;
import com.example.techshop.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
@Slf4j(topic = "Employee-Setting-Controller")
public class EmployeeSettingController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;


    @GetMapping("/employee/info")
    public String getEmployeeInfo(HttpServletRequest request, Model model) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("id") == null) {
            return "redirect:/login";
        }

        Long userId = (Long) session.getAttribute("id");
        User user = userService.getUserById(userId);

        model.addAttribute("user",user);
        return "employee/setting-info/info";
    }

    @PostMapping("/employee/update-info")
    public String updateEmployeeInfo(@ModelAttribute("user") User user,
                                     HttpServletRequest request,
                                     RedirectAttributes redirectAttributes) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("id") == null) {
            return "redirect:/login";
        }

        Long userId = (Long) session.getAttribute("id");
        User existingUser = userService.getUserById(userId);

        // Cập nhật thông tin mới từ form
        existingUser.setFullName(user.getFullName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPhone(user.getPhone());
        existingUser.setAddress(user.getAddress());

        userService.handleSaveUser(existingUser); // lưu lại

        redirectAttributes.addFlashAttribute("message", "Cập nhật thông tin thành công!");
        return "redirect:/employee/info";
    }

    @GetMapping("/employee/change-password")
    public String changePassword(Model model) {
        return "employee/setting-info/change-password";
    }

    @PostMapping("/employee/change-password")
    public String changePassword(Model model,
                                 @RequestParam String currentPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 Principal principal,
                                 RedirectAttributes redirectAttributes) {
        String email = principal.getName();
        User employeeCurrent = userService.getUSerByEmail(email);
        log.info("Current user name = " + employeeCurrent.getFullName());

        if(!passwordEncoder.matches(currentPassword, employeeCurrent.getPassword())) {
            redirectAttributes.addFlashAttribute("error", "Mật khẩu hiện tại không đúng.");
            return "redirect:/employee/change-password";
        }

        if(!newPassword.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("error","Mật khẩu mới không khớp");
            return "redirect:/employee/change-password";
        }

        employeeCurrent.setPassword(passwordEncoder.encode(newPassword));
        userService.handleSaveUser(employeeCurrent);

        return "redirect:/employee/setting-info/update-success";
    }


    @GetMapping("/employee/setting-info/update-success")
    public String updateSuccess() {
        return "employee/setting-info/update-success";
    }
}
