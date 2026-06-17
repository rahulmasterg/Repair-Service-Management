// package repairsiteproject.rahul.repairsite.controller;

// import repairsiteproject.rahul.repairsite.model.Product;
// import repairsiteproject.rahul.repairsite.service.ProductService;

// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.*;

// @Controller
// @RequestMapping("/admin")
// public class AdminProductController {

//     private final ProductService service;

//     public AdminProductController(ProductService service) {
//         this.service = service;
//     }

//     // LOAD DASHBOARD (VERY IMPORTANT)
//     // @GetMapping("/dashboard")
//     // public String loadDashboard(Model model) {

//     //     model.addAttribute("product", new Product()); 
//     //     model.addAttribute("products", service.getAllProducts());

//     //     return "admin/admin_dashboard";
//     // }

//     // ➕ SAVE PRODUCT (ADD + UPDATE)
//     @PostMapping("/products/save")
//     public String saveProduct(@ModelAttribute Product product) {

//         if (product.getId() != null) {
//             service.updateProduct(product.getId(), product);
//         } else {
//             service.addProduct(product);
//         }

//         return "redirect:/admin/dashboard";
//     }

//     // DELETE
//     @GetMapping("/products/delete/{id}")
//     public String delete(@PathVariable Long id) {
//         service.deleteProduct(id);
//         return "redirect:/admin/dashboard";
//     }

//     // EDIT (LOAD DATA INTO FORM)
//     @GetMapping("/products/edit/{id}")
//     public String edit(@PathVariable Long id, Model model) {

//         Product product = service.getProductById(id);

//         model.addAttribute("product", product); // preload form
//         model.addAttribute("products", service.getAllProducts());

//         return "admin/admin_dashboard";
//     }
// }