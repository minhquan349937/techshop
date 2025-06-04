package com.example.techshop.controller.client;

import com.example.techshop.domain.Product;
import com.example.techshop.domain.DTO.RegisterDTO;
import com.example.techshop.domain.Order;
import com.example.techshop.domain.User;
import com.example.techshop.service.OrderService;
import com.example.techshop.service.ProductService;
import com.example.techshop.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
@Slf4j(topic = "Client-HomeController")
public class HomePageController {

    private final ProductService productService;
    private final UserService userService;
    private final OrderService orderService;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/")
    public String homePage(Model model) {
        List<Product> allProducts = productService.getAllProducts();
        allProducts.sort((p1,p2) -> p2.getSold() > p1.getSold() ? 1 : -1);
        List<Product> top10Products = allProducts.stream().limit(10).collect(Collectors.toList());
        model.addAttribute("products", top10Products);
        return "client/homepage/show";
    }


    @GetMapping("/register")
    public String getRegisterPage(Model model) {
        model.addAttribute("registerUser", new RegisterDTO());
        return "client/auth/register";
    }
    @PostMapping("/register")
    public String handleRegister(@ModelAttribute("registerUser")
                                 @Valid RegisterDTO registerDTO,
                                 BindingResult bindingResult
    ) {

        if (bindingResult.hasErrors()) {
            return "client/auth/register";
        }
        User user = userService.registerDTOtoUser(registerDTO);
        String hashPassword = passwordEncoder.encode(user.getPassword());

        user.setPassword(hashPassword);
        user.setRole(userService.getRoleByName("USER"));
        userService.handleSaveUser(user);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String getLoginPage(Model model) {

        return "client/auth/login";
    }

    @GetMapping("/access-deny")
    public String getDenyPage(Model model) {

        return "client/auth/deny";
    }

    @GetMapping("/order-history")
    public String getOrderHistoryPage(Model model, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        User user = new User();

        long id =(long) session.getAttribute("id");
        user.setId(id);
        //Cart cart = this.productService.getCartByUser(user);
        List<Order> orders = this.orderService.findOrdersByUser(user);

        model.addAttribute("orders", orders);
        return "client/cart/order-history";
    }

    @GetMapping("/setting-info")
    public String getSettingInfoPage(HttpServletRequest request, Model model) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("id") == null) {
            return "redirect:/login";
        }

        Long userId = (Long) session.getAttribute("id");
        User user = userService.getUserById(userId);

        model.addAttribute("user", user);
        return "client/setting/setting-info";
    }

    @GetMapping("update-success")
    public String getUpdateSuccessPage(Model model) {

        return "client/setting/update-success";
    }

    @PostMapping("/setting-info")
    public String handleSettingInfo(@ModelAttribute("user") User userForm,
                                    HttpServletRequest request,
                                    RedirectAttributes redirectAttributes) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("id") == null) {
            return "redirect:/login";
        }

        Long userId = (Long) session.getAttribute("id");
        User existingUser = userService.getUserById(userId);

        // Cập nhật thông tin mới từ form
        existingUser.setFullName(userForm.getFullName());
        existingUser.setEmail(userForm.getEmail());
        existingUser.setPhone(userForm.getPhone());
        existingUser.setAddress(userForm.getAddress());

        userService.handleSaveUser(existingUser); // lưu lại

        redirectAttributes.addFlashAttribute("message", "Cập nhật thông tin thành công!");
        return "redirect:/update-success";
    }


    @GetMapping("/change-password")
    public String getChangePasswordPage(HttpServletRequest request, Model model) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("id") == null) {
            return "redirect:/login";
        }

        Long userId = (Long) session.getAttribute("id");
        User user = userService.getUserById(userId);

        model.addAttribute("user", user);
        return "client/setting/change-password";
    }

    @PostMapping("/client/change-password")
    public String changePassword(Model model,
                                 @RequestParam String currentPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 Principal principal,
                                 RedirectAttributes redirectAttributes) {
        String email = principal.getName();
        User userCurrent = userService.getUSerByEmail(email);
        log.info("Current user name = " + userCurrent.getFullName());

        if(!passwordEncoder.matches(currentPassword, userCurrent.getPassword())) {
            redirectAttributes.addFlashAttribute("error", "Mật khẩu hiện tại không đúng.");
            return "redirect:/client/setting/change-password";
        }

        if(!newPassword.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("error","Mật khẩu mới không khớp");
            return "redirect:/client/setting/change-password";
        }

        userCurrent.setPassword(passwordEncoder.encode(newPassword));
        userService.handleSaveUser(userCurrent);

        return "redirect:/setting-info/update-success";
    }

    @GetMapping("/setting-info/update-success")
    public String updateSuccess() {
        return "client/setting/update-success";
    }

}
