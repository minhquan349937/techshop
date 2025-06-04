package com.example.techshop.controller.employee;

import com.example.techshop.domain.Brand;
import com.example.techshop.domain.Category;
import com.example.techshop.domain.Product;
import com.example.techshop.repository.ProductRepository;
import com.example.techshop.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Controller
@RequiredArgsConstructor
public class EmployeeProductController {

    private final UploadService uploadService;
    private final ProductService productService;
    private final CategoryService categoryService;
    private final BrandService brandService;
    private final ReviewService reviewService;
    private final ProductRepository productRepository;

    @GetMapping("employee/product")
    public String getProductPage(Model model, @RequestParam("page") Optional<String> optionalPage) {
        int page = 1;
        try {
            if (optionalPage.isPresent()) {
                page = Integer.parseInt(optionalPage.get());
            } else {
                // page = 1
            }
        } catch (Exception e) {
            // page = 1
        }
        Pageable pageable = PageRequest.of(page - 1, 5);
        Page<Product> arrProduct = productService.getAllProducts(pageable);
        List<Product> listProducts = arrProduct.getContent();

        model.addAttribute("products", listProducts);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", arrProduct.getTotalPages());
        return "employee/product/show";
    }

    @GetMapping("employee/product/create")
    public String getProductListPage(Model model) {
        model.addAttribute("newProduct", new Product());
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("brands",brandService.findAll());
        return "employee/product/create";
    }

    @PostMapping("employee/product/create")
    public String createProductPage(Model model,
                                 @ModelAttribute("newProduct") @Valid Product newProduct,
                                 BindingResult bindingResult,
                                 @RequestParam("File") MultipartFile file) {

        // In ra lỗi nếu có
        List<FieldError> errors = bindingResult.getFieldErrors();
        for (FieldError error : errors) {
            System.out.println(">>> " + error.getField() + " - " + error.getDefaultMessage());
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll());
            model.addAttribute("brands", brandService.findAll());
            return "employee/product/create";
        }

        // Lưu ảnh
        String imgPath = uploadService.handleSaveFile(file, "products");
        newProduct.setImage(imgPath);

        // Lấy danh sách Category từ ID (nếu chỉ mới set ID trong form)
        Set<Category> categoryEntities = new HashSet<>();
        for (Category cat : newProduct.getCategories()) {
            Category fullCategory = categoryService.getCategoryById(cat.getId());
            if (fullCategory != null) {
                categoryEntities.add(fullCategory);
            }
        }
        newProduct.setCategories(categoryEntities);

        Set<Brand> brandEntities = new HashSet<>();
        for (Brand brand : newProduct.getBrands()) {
            Brand fullBrand = brandService.getBrandById(brand.getId());
            if (fullBrand != null) {
                brandEntities.add(fullBrand);
            }
        }
        newProduct.setBrands(brandEntities);

        // Lưu product
        productService.saveProduct(newProduct);

        return "redirect:/employee/product";
    }

    @GetMapping("employee/product/{id}")
    public String productDetail(@PathVariable("id") Long id, Model model) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/employee/product";
        }
        model.addAttribute("product", product);
        return "employee/product/detail";
    }

    @GetMapping("employee/product/update/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Product product = productService.getProductById(id);
        List<Category> categories = categoryService.findAll();
        List<Brand> brands = brandService.findAll();

        model.addAttribute("productUpdate", product);
        model.addAttribute("categories", categories);
        model.addAttribute("brands", brands);

        return "employee/product/update";
    }

    @PostMapping("employee/product/update")
    public String updateProduct(@Valid @ModelAttribute("productUpdate") Product product,
                             BindingResult result,
                             @RequestParam("File") MultipartFile file,
                             Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll());
            model.addAttribute("brands", brandService.findAll());
            return "employee/product/update";
        }
        Product product1 = productService.getProductById(product.getId());
        String imgPath = uploadService.handleSaveFile(file, "products");
        if ( product1 != null) {
            product1.setImage(imgPath);
            product1.setName(product.getName());
            product1.setBrands(product.getBrands());
            product1.setPrice(product.getPrice());
            product1.setCategories(product.getCategories());
            product1.setBrands(product.getBrands());
            product1.setDetailDesc(product.getDetailDesc());
            productService.saveProduct(product1);
        }

        return "redirect:/employee/product"; // quay lại danh sách
    }

    @GetMapping("employee/product/delete/{id}")
    public String showDeleteProductPage(@PathVariable("id") Long id, Model model) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/employee/product";
        }
        model.addAttribute("id", id);
        model.addAttribute("productDelete", product);
        return "employee/product/delete";
    }

    @Transactional
    @PostMapping("employee/product/delete")
    public String deleteProduct(@ModelAttribute("productDelete") Product product) {
        // Xóa liên kết 2 chiều (nếu bạn có quan hệ 2 chiều trong Category và Brand)
        Product product1 = productService.getProductById(product.getId());
        for (Category category : product1.getCategories()) {
            category.getProducts().remove(product1); // nếu có mappedBy trong Category
        }

        for (Brand brand : product1.getBrands()) {
            brand.getProducts().remove(product1);
        }

        // Xóa tất cả liên kết với Category và Brand
        product1.getCategories().clear();
        product1.getBrands().clear();

        // Lưu lại để cập nhật bảng product_category
        productService.saveProduct(product1);
        productService.deleteProduct(product1.getId());
        return "redirect:/employee/product";
    }
}
