package com.taller_modulo_1.controllers;

import com.taller_modulo_1.models.Home;
import com.taller_modulo_1.service.HomeCategoryService;
import com.taller_modulo_1.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.stream.Collectors;

@Controller
public class HomeController {
    @Autowired
    HomeService homeService;

    @Autowired
    HomeCategoryService homeCategoryService;

    @GetMapping("/")
    public String home(Model model, Authentication authentication) {
        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));
        model.addAttribute("role", role);
        model.addAttribute("homes", homeService.geAllHomes());
        return "home/home";
    }

    @GetMapping("/add-home")
    public String getFormHome(@ModelAttribute Home home, Model model) {
        model.addAttribute("categories", homeCategoryService.getAllHomeCategories());
        model.addAttribute("home", new Home());
        return "home/add-home";
    }

    @PostMapping("/add-home")
    public String addHome(@ModelAttribute Home home) {
        homeService.saveHome(home);
        return "redirect:/";
    }

    @GetMapping("/home/edit/{id}")
    public String getFormHomeEdit(@PathVariable Long id, Model model) {
        Home home = homeService.getHomeId(id).orElseThrow();
        model.addAttribute("home", home);
        model.addAttribute("categories", homeCategoryService.getAllHomeCategories());
        return "home/add-home";
    }

    @PostMapping("/home/edit/{id}")
    public String updateHome(@PathVariable Long id, @ModelAttribute Home home) {
        home.setId(id);
        homeService.saveHome(home);
        return "redirect:/";
    }

    @PostMapping("/home/delete/{id}")
    public String deleteHome(@PathVariable Long id) {
        homeService.deleteHome(id);
        return "redirect:/";
    }


}
