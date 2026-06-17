package repairsiteproject.rahul.repairsite.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import repairsiteproject.rahul.repairsite.model.ServiceEntity;
import repairsiteproject.rahul.repairsite.service.ServiceService;

@Controller
public class ServiceController {

    private final ServiceService serviceService;

    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    // ===============================
    // USER SIDE (NO LOGIN)
    // ===============================
    @GetMapping("/services")
    public String viewServices(Model model) {
        model.addAttribute("services", serviceService.getAll());
        return "services"; // user page
    }

    // ===============================
    // ADMIN CRUD
    // ===============================

    // SAVE (ADD + UPDATE)
    @PostMapping("/admin/services/save")
    public String save(@ModelAttribute ServiceEntity service) {

        if (service.getId() != null) {
            ServiceEntity existing = serviceService.getById(service.getId());

            if (existing != null) {
                existing.setTitle(service.getTitle());
                existing.setDescription(service.getDescription());
                existing.setImageUrl(service.getImageUrl());

                serviceService.save(existing);
            }
        } else {
            serviceService.save(service);
        }

        return "redirect:/admin/dashboard";
    }

    // EDIT
    @GetMapping("/admin/services/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {

        model.addAttribute("service", serviceService.getById(id));
        model.addAttribute("services", serviceService.getAll());

        model.addAttribute("activeSection", "services");

        return "admin/admin_dashboard";
    }

    // DELETE
    @GetMapping("/admin/services/delete/{id}")
    public String delete(@PathVariable Long id) {
        serviceService.delete(id);
        return "redirect:/admin/dashboard";
    }
}