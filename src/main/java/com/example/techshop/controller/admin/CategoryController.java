package com.example.techshop.controller.admin;

import com.example.techshop.domain.Category;
import com.example.techshop.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("admin/product/category")
    public String getCategoryPage(Model model){
        model.addAttribute("categories", categoryService.findAll());
        return "admin/product/category";
    }

    @GetMapping("/admin/product/createCategory")
    public String getCategoryCreate(Model model) {
        model.addAttribute("newCategory", new Category());
        return "admin/product/createCategory";
    }

    @PostMapping("/admin/product/createCategory")
    public String createCategoryPage  (Model model,
                                 @ModelAttribute("newCategory") @Valid Category category,
                                 BindingResult newCategoryBindingResult) {

        List<FieldError> errors = newCategoryBindingResult.getFieldErrors();
        for (FieldError error : errors) {
            System.out.println(">>> " + error.getField() + " - " + error.getDefaultMessage());
        }

        if (newCategoryBindingResult.hasErrors()) {
            return "admin/product/createCategory";
        }
        // Save
        this.categoryService.save(category);
        return "redirect:/admin/product/category";
    }
    @GetMapping("admin/product/category/{id}")
    public String categoryDetail(@PathVariable("id") Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        Long productCount = categoryService.countProductByCategoryId(id);
        if (category == null) {
            return "redirect:/admin/product/category";
        }
        model.addAttribute("category", category);
        model.addAttribute("productCount", productCount);
        return "admin/product/detailCategory";
    }

    @GetMapping("admin/product/updateCategory/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        model.addAttribute("categoryUpdate", category);
        return "admin/product/updateCategory";
    }

    @PostMapping("admin/product/updateCategory")
    public String updateCategory(@Valid @ModelAttribute("categoryUpdate") Category category,
                                 BindingResult result) {
        if (result.hasErrors()) {
            return "admin/product/updateCategory";
        }

        Category category1 = categoryService.getCategoryById(category.getId());
        if (category1 != null) {
            category1.setName(category.getName());
            category1.setDescription(category.getDescription());
            this.categoryService.save(category1);
        }
        return "redirect:/admin/product/category";
    }

    @GetMapping("admin/product/deleteCategory/{id}")
    public String showDeleteCategoryPage(@PathVariable("id") Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        if (category == null) {
            return "redirect:/admin/product/category";
        }
        model.addAttribute("id", id);
        model.addAttribute("categoryDelete", category);
        return "admin/product/deleteCategory";
    }

    @PostMapping("admin/product/deleteCategory")
    public String deleteCategory(@ModelAttribute("categoryDelete") Category category) {
        categoryService.deleteCategoryById(category.getId());
        return "redirect:/admin/product/category";
    }


}
