package repairsiteproject.rahul.repairsite.controller;

// import repairsiteproject.rahul.repairsite.model.ServiceItem;
//import repairsiteproject.rahul.repairsite.repository.ServiceRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    // private final LoginRepository loginRepository;

    // public LoginController(LoginRepository loginRepository) {
    //     this.loginRepository = loginRepository;
    // }

    @GetMapping("/login")
    public String logins(Model model) {
        model.addAttribute("title", "Login");
       // model.addAttribute("login", loginRepository.findAll());
        return "Customer/login";
    }
}
