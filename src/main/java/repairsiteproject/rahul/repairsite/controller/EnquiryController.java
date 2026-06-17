package repairsiteproject.rahul.repairsite.controller;

import repairsiteproject.rahul.repairsite.model.Enquiry;
import repairsiteproject.rahul.repairsite.service.EnquiryService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enquiries")
@CrossOrigin
public class EnquiryController {

    private final EnquiryService enquiryService;

    public EnquiryController(EnquiryService enquiryService) {
        this.enquiryService = enquiryService;
    }

    // Create enquiry
    @PostMapping
    public Enquiry createEnquiry(@RequestBody Enquiry enquiry) {
        return enquiryService.createEnquiry(enquiry);
    }

    // Get all enquiries
    @GetMapping
    public List<Enquiry> getAllEnquiries() {
        return enquiryService.getAllEnquiries();
    }

    // Get by ID
    @GetMapping("/{id}")
    public Enquiry getEnquiry(@PathVariable Long id) {
        return enquiryService.getEnquiryById(id);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteEnquiry(@PathVariable Long id) {
        enquiryService.deleteEnquiry(id);
        return "Enquiry deleted successfully";
    }
}