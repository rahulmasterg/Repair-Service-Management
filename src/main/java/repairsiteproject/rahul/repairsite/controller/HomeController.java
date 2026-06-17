package repairsiteproject.rahul.repairsite.controller;

import repairsiteproject.rahul.repairsite.repository.ServiceRepository;
import repairsiteproject.rahul.repairsite.repository.FeedbackRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ServiceRepository serviceRepository;
    private final FeedbackRepository feedbackRepository;

    public HomeController(ServiceRepository serviceRepository, FeedbackRepository feedbackRepository) {
        this.serviceRepository = serviceRepository;
        this.feedbackRepository = feedbackRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Home");
        model.addAttribute("services", serviceRepository.findAll());
        model.addAttribute("feedbacks", feedbackRepository.findAll());
        return "home";
    }
}
