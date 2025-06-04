package com.example.techshop.controller.admin;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import com.example.techshop.domain.User;
import com.example.techshop.service.UploadService;
import com.example.techshop.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@Slf4j(topic = "USER-CONTROLLER")
public class UserController {

    private final UserService userService;
    private final UploadService uploadService;
    private final PasswordEncoder passwordEncoder;


    @RequestMapping("/")
    public String getHomePage(Model model) {
        model.addAttribute("dat", "Hello form model");
        return "hello";
    }


    @GetMapping("/admin/user/create")
    public String getAdminPage(Model model) {
        model.addAttribute("newUser", new User());
        return "admin/user/create";
    }

    @RequestMapping("/admin/user")
    public String getTableUser(Model model,
                               @RequestParam("page") Optional<String> optionalPage,
                               @RequestParam(value = "name", required = false) String name,
                               @RequestParam(value = "role", required = false) String role) {
        int page = 1;
        try {
            if (optionalPage.isPresent()) {
                page = Integer.parseInt(optionalPage.get());
            } else {
                page = 1;
            }
        } catch (Exception e) {
            page = 1;
        }
        Pageable pageable = PageRequest.of(page - 1, 10);
        Page<User> users = userService.getAllUsers(name,role,pageable);
        List<User> listUsers = users.getContent();

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", users.getTotalPages());
        model.addAttribute("users", listUsers);

        return "admin/user/show";
    }

    @RequestMapping("/admin/user/{id}")
    public String getDetailUser(Model model, @PathVariable Long id) {
        System.out.println("user id = " + id);
        User user = userService.getUserById(id);

        // String roleName = user.getRole().getName();
        model.addAttribute("id", id);
        model.addAttribute("email", user.getEmail());
        model.addAttribute("fullName", user.getFullName());
        model.addAttribute("address", user.getAddress());
        if (user.getRole() != null) {
            model.addAttribute("roleName", user.getRole().getName());
        }
        return "admin/user/detail";
    }

    @PostMapping("/admin/user/create")
    public String createUserPage(Model model,
                                 @ModelAttribute("newUser") @Valid User user,
                                 BindingResult newUserBindingResult,
                                 @RequestParam("File") MultipartFile file) {

        List<FieldError> errors = newUserBindingResult.getFieldErrors();
        for (FieldError error : errors) {
            System.out.println(">>> " + error.getField() + " - " + error.getDefaultMessage());
        }

        if (newUserBindingResult.hasErrors()) {
            return "admin/user/create";
        }

        String avatar = uploadService.handleSaveFile(file, "avatar");
        String hashPassword = passwordEncoder.encode(user.getPassword());

        user.setAvatar(avatar);
        user.setPassword(hashPassword);
        user.setRole(userService.getRoleByName(user.getRole().getName()));
        // Save
        userService.handleSaveUser(user);
        return "redirect:/admin/user";
    }

    @RequestMapping("/admin/user/update/{id}")
    public String getUpdateUserPage(Model model, @PathVariable Long id) {
        User currentUser = userService.getUserById(id);
        model.addAttribute("userUpdate", currentUser);
        return "admin/user/update";
    }

    @PostMapping("/admin/user/update")
    public String updateUser(Model model,
                             @ModelAttribute("userUpdate") @Valid User userU,
                             BindingResult userBindingResult,
                             @RequestParam("File") MultipartFile file) {

        List<FieldError> errors = userBindingResult.getFieldErrors();
        for (FieldError error : errors) {
            System.out.println(">>> " + error.getField() + " - " + error.getDefaultMessage());
        }
        if (userBindingResult.hasFieldErrors("fullName")) {
            return "admin/user/update";
        }

        User currentUser = userService.getUserById(userU.getId());
        String avatar = uploadService.handleSaveFile(file, "avatar");

        if (currentUser != null) {
            currentUser.setFullName(userU.getFullName());
            currentUser.setAddress(userU.getAddress());
            currentUser.setPhone(userU.getPhone());
            currentUser.setRole(userService.getRoleByName(userU.getRole().getName()));
            currentUser.setAvatar(avatar);

            userService.handleSaveUser(currentUser);
        }

        return "redirect:/admin/user";
    }

    @GetMapping("/admin/user/delete/{id}")
    public String getDeleteUserPage(Model model, @PathVariable Long id) {
        model.addAttribute("id", id);
        // User user = new User();
        // user.setId(id);
        model.addAttribute("deleteUser", new User());
        return "admin/user/delete";
    }

    @PostMapping("/admin/user/delete")
    public String postDeleteUser(Model model, @ModelAttribute("newUser") User ntd) {
        userService.deleteAUser(ntd.getId());
        return "redirect:/admin/user";
    }

    @GetMapping("/admin/info")
    public String getAdminInfo(HttpServletRequest request, Model model) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("id") == null) {
            return "redirect:/login";
        }

        Long userId = (Long) session.getAttribute("id");
        User user = userService.getUserById(userId);

        model.addAttribute("user",user);
        return "admin/setting-info/info";
    }

    @PostMapping("/admin/update-info")
    public String updateAdminInfo(@ModelAttribute("user") User user,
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
        return "redirect:/admin/info";
    }

    @GetMapping("/admin/change-password")
    public String changePassword(Model model) {
        return "admin/setting-info/change-password";
    }

    @PostMapping("/admin/change-password")
    public String changePassword(Model model,
                                 @RequestParam String currentPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 Principal principal,
                                 RedirectAttributes redirectAttributes) {
        String email = principal.getName();
        User adminCurrent = userService.getUSerByEmail(email);
        log.info("Current user name = " + adminCurrent.getFullName());

        if(!passwordEncoder.matches(currentPassword, adminCurrent.getPassword())) {
            redirectAttributes.addFlashAttribute("error", "Mật khẩu hiện tại không đúng.");
            return "redirect:/admin/change-password";
        }

        if(!newPassword.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("error","Mật khẩu mới không khớp");
            return "redirect:/admin/change-password";
        }

        adminCurrent.setPassword(passwordEncoder.encode(newPassword));
        userService.handleSaveUser(adminCurrent);

        return "redirect:/admin/setting-info/update-success";
    }


    @GetMapping("/admin/setting-info/update-success")
    public String updateSuccess() {
        return "admin/setting-info/update-success";
    }
}
