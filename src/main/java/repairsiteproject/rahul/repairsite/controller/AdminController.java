package repairsiteproject.rahul.repairsite.controller;

import repairsiteproject.rahul.repairsite.dto.AdminDTO;
import repairsiteproject.rahul.repairsite.dto.LoginRequest;
import repairsiteproject.rahul.repairsite.model.Admin;
import repairsiteproject.rahul.repairsite.model.Product;
import repairsiteproject.rahul.repairsite.model.ServiceEntity;
import repairsiteproject.rahul.repairsite.service.AdminService;
import repairsiteproject.rahul.repairsite.service.ProductService;
import repairsiteproject.rahul.repairsite.service.ServiceService;
import repairsiteproject.rahul.repairsite.util.JwtUtil;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.Authentication;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import java.util.List;

@Controller
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {

    private final AdminService adminService;
    private final ProductService productService;
    private final ServiceService serviceService;
    private final JwtUtil jwtUtil;

    public AdminController(AdminService adminService,
                           JwtUtil jwtUtil,
                           ProductService productService,
                           ServiceService serviceService) {
        this.adminService = adminService;
        this.jwtUtil = jwtUtil;
        this.productService = productService;
        this.serviceService = serviceService;
    }

    // ===============================
    // THYMELEAF PAGE ROUTES
    // ===============================

    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("loginRequest", new LoginRequest());
        return "admin/admin_login";
    }

    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("admin", new AdminDTO());
        return "admin/admin_register";
    }

    // DASHBOARD (ADMIN + PRODUCTS)
    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication auth) {

        model.addAttribute("username", auth.getName());
        model.addAttribute("roles", auth.getAuthorities());

        // Admin form
        model.addAttribute("admin", new AdminDTO());

        // PRODUCT DATA (FIXES YOUR ISSUE)
        if (!model.containsAttribute("product")) {
            model.addAttribute("product", new Product());
        }
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("service", new ServiceEntity());
        model.addAttribute("services", serviceService.getAll());

        return "admin/admin_dashboard";
    }

    // ===============================
    // ADMIN FORM SUBMIT
    // ===============================

    @PostMapping("/register")
    public String registerAdmin(
            @Valid @ModelAttribute("admin") AdminDTO adminDTO,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "admin/admin_register";
        }

        if (adminService.existsByEmail(adminDTO.getEmail())) {
            model.addAttribute("error", "Email already exists!");
            return "admin/admin_register";
        }

        if (adminService.existsByUsername(adminDTO.getUsername())) {
            model.addAttribute("error", "Username already exists!");
            return "admin/admin_register";
        }

        adminService.registerAdmin(adminDTO);

        return "redirect:/admin/login?success";
    }

    @PostMapping("/login")
    public String loginAdmin(@ModelAttribute LoginRequest request,
                            HttpSession session,
                            Model model) {

        try {
            Admin admin = adminService.login(
                    request.getUsername(),
                    request.getPassword()
            );

            session.setAttribute("admin", admin);

            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(
                            admin.getUsername(),
                            null,
                            List.of(new SimpleGrantedAuthority("ROLE_" + admin.getRole()))
                    );

            SecurityContext context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(auth);
            SecurityContextHolder.setContext(context);

            session.setAttribute(
                    HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                    context
            );

            return "redirect:/admin/dashboard";

        } catch (Exception e) {
            model.addAttribute("error", "Invalid username or password");
            return "admin/admin_login";
        }
    }

    // LOGOUT
    @PostMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();
        SecurityContextHolder.clearContext();

        return "redirect:/admin/login?logout";
    }

    // ===============================
    // 🔹 PRODUCT MANAGEMENT
    // ===============================

    // SAVE (ADD + UPDATE)
    @PostMapping("/products/save")
    public String saveProduct(@ModelAttribute Product product) {

        System.out.println("Submitted Product ID: " + product.getId());

        // Direct save (JPA handles both insert & update)
        productService.addProduct(product);

        return "redirect:/admin/dashboard";
    }


    // DELETE
    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);

        return "redirect:/admin/dashboard";
    }


    // EDIT (LOAD INTO FORM)
    @GetMapping("/products/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model, Authentication auth) {

        Product product = productService.getProductById(id);

        if (product == null) {
            return "redirect:/admin/dashboard";
        }

        // IMPORTANT: DO NOT OVERRIDE THIS
        model.addAttribute("product", product);

        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("admin", new AdminDTO());

        model.addAttribute("username", auth.getName());
        model.addAttribute("roles", auth.getAuthorities());

        // UI CONTROL
        model.addAttribute("activeSection", "products");
        model.addAttribute("activeProductView", "addProduct");

        return "admin/admin_dashboard";
    }

    // ===============================
    // 🔹 REST APIs (JWT)
    // ===============================

    @ResponseBody
    @PostMapping("/api/register")
    public Admin register(@RequestBody AdminDTO adminDTO) {
        return adminService.registerAdmin(adminDTO);
    }

    @ResponseBody
    @PostMapping("/api/login")
    public String login(@RequestBody LoginRequest request) {
        Admin admin = adminService.login(
                request.getUsername(),
                request.getPassword()
        );

        return jwtUtil.generateToken(admin.getUsername());
    }

    @ResponseBody
    @GetMapping("/api/all")
    public List<Admin> getAllAdmins() {
        return adminService.getAllAdmins();
    }
}