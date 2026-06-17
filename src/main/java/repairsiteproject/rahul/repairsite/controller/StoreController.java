
package repairsiteproject.rahul.repairsite.controller;

//import repairsiteproject.rahul.repairsite.repository.ProductRepository;
import repairsiteproject.rahul.repairsite.service.ProductService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StoreController {

    private final ProductService productService;

    public StoreController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/store")
    public String viewStore(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "store";
    }
}
