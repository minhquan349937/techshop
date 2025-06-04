package com.example.techshop.controller.employee;

import com.example.techshop.domain.Category;
import com.example.techshop.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class EmployeeCategoryController {

    private final CategoryService categoryService;

    @GetMapping("employee/product/category")
    public String getCategoryPage(Model model){
        model.addAttribute("categories", categoryService.findAll());
        return "employee/product/category";
    }

    @GetMapping("/employee/product/createCategory")
    public String getCategoryCreate(Model model) {
        model.addAttribute("newCategory", new Category());
        return "employee/product/createCategory";
    }

    @PostMapping("/employee/product/createCategory")
    public String createCategoryPage  (Model model,
                                 @ModelAttribute("newCategory") @Valid Category category,
                                 BindingResult newCategoryBindingResult) {

        List<FieldError> errors = newCategoryBindingResult.getFieldErrors();
        for (FieldError error : errors) {
            System.out.println(">>> " + error.getField() + " - " + error.getDefaultMessage());
        }

        if (newCategoryBindingResult.hasErrors()) {
            return "employee/product/createCategory";
        }
        // Save
        this.categoryService.save(category);
        return "redirect:/employee/product/category";
    }
    @GetMapping("employee/product/category/{id}")
    public String categoryDetail(@PathVariable("id") Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        Long productCount = categoryService.countProductByCategoryId(id);
        if (category == null) {
            return "redirect:/employee/product/category";
        }
        model.addAttribute("category", category);
        model.addAttribute("productCount", productCount);
        return "employee/product/detailCategory";
    }

    @GetMapping("employee/product/updateCategory/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        model.addAttribute("categoryUpdate", category);
        return "employee/product/updateCategory";
    }

    @PostMapping("employee/product/updateCategory")
    public String updateCategory(@Valid @ModelAttribute("categoryUpdate") Category category,
                                 BindingResult result) {
        if (result.hasErrors()) {
            return "employee/product/updateCategory";
        }

        Category category1 = categoryService.getCategoryById(category.getId());
        if (category1 != null) {
            category1.setName(category.getName());
            category1.setDescription(category.getDescription());
            this.categoryService.save(category1);
        }
        return "redirect:/employee/product/category";
    }

    @GetMapping("employee/product/deleteCategory/{id}")
    public String showDeleteCategoryPage(@PathVariable("id") Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        if (category == null) {
            return "redirect:/employee/product/category";
        }
        model.addAttribute("id", id);
        model.addAttribute("categoryDelete", category);
        return "employee/product/deleteCategory";
    }

    @PostMapping("employee/product/deleteCategory")
    public String deleteCategory(@ModelAttribute("categoryDelete") Category category) {
        categoryService.deleteCategoryById(category.getId());
        return "redirect:/employee/product/category";
    }


}
