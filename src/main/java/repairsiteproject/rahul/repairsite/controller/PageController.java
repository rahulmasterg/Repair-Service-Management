package repairsiteproject.rahul.repairsite.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import repairsiteproject.rahul.repairsite.model.Product;
import java.util.*;
import java.math.BigDecimal;

//import repairsiteproject.rahul.repairsite.repository.ProductRepository;
//import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/contact")
    public String contactPage() {
        return "contact"; // this will open services.html
    }

}