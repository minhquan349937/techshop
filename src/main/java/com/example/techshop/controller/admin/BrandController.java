package com.example.techshop.controller.admin;

import com.example.techshop.domain.Brand;
import com.example.techshop.repository.BrandRepository;
import com.example.techshop.service.BrandService;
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
public class BrandController {

    private final BrandService brandService;

    @GetMapping("admin/product/brand")
    public String getBrandPage(Model model){
        model.addAttribute("brands", brandService.findAll());
        return "admin/product/brand";
    }

    @GetMapping("/admin/product/createBrand")
    public String getBrandCreate(Model model) {
        model.addAttribute("newBrand", new Brand());
        return "admin/product/createBrand";
    }

    @PostMapping("/admin/product/createBrand")
    public String createBrandPage  (Model model,
                                    @ModelAttribute("newBrand") @Valid Brand brand,
                                    BindingResult newBrandBindingResult) {

        List<FieldError> errors = newBrandBindingResult.getFieldErrors();
        for (FieldError error : errors) {
            System.out.println(">>> " + error.getField() + " - " + error.getDefaultMessage());
        }

        if (newBrandBindingResult.hasErrors()) {
            return "admin/product/createBrand";
        }
        // Save
        brandService.save(brand);
        return "redirect:/admin/product/brand";
    }
    @GetMapping("admin/product/brand/{id}")
    public String brandDetail(@PathVariable("id") Long id, Model model) {
        Brand brand = brandService.getBrandById(id);
        Long productCount = brandService.countProductByBrandId(id);
        if (brand == null) {
            return "redirect:/admin/product/brand";
        }
        model.addAttribute("brand", brand);
        model.addAttribute("productCount", productCount);
        return "admin/product/detailBrand";
    }

    @GetMapping("admin/product/updateBrand/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Brand brand = brandService.getBrandById(id);
        model.addAttribute("brandUpdate", brand);
        return "admin/product/updateBrand";
    }

    @PostMapping("admin/product/updateBrand")
    public String updateBrand(@Valid @ModelAttribute("brandUpdate") Brand brand,
                              BindingResult result) {
        if (result.hasErrors()) {
            return "admin/product/updateBrand";
        }

        Brand brand1 = brandService.getBrandById(brand.getId());
        if (brand1 != null) {
            brand1.setName(brand.getName());
            brand1.setDescription(brand.getDescription());
            this.brandService.save(brand1);
        }
        return "redirect:/admin/product/brand";
    }

    @GetMapping("admin/product/deleteBrand/{id}")
    public String showDeleteBrandPage(@PathVariable("id") Long id, Model model) {
        Brand brand = brandService.getBrandById(id);
        if (brand == null) {
            return "redirect:/admin/product/brand";
        }
        model.addAttribute("id", id);
        model.addAttribute("brandDelete", brand);
        return "admin/product/deleteBrand";
    }

    @PostMapping("admin/product/deleteBrand")
    public String deleteBrand(@ModelAttribute("brandDelete") Brand brand) {
        brandService.deleteBrandById(brand.getId());
        return "redirect:/admin/product/brand";
    }

}
