package repairsiteproject.rahul.repairsite.controller;

// import repairsiteproject.rahul.repairsite.model.ServiceItem;
import repairsiteproject.rahul.repairsite.repository.ServiceRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {

    private final ServiceRepository serviceRepository;

    public AboutController(ServiceRepository aboutRepository) {
        this.serviceRepository = aboutRepository;
    }

    @GetMapping("/about")
    public String services(Model model) {
        model.addAttribute("title", "About");
        model.addAttribute("services", serviceRepository.findAll());
        return "about";
    }
}
