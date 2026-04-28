package com.example.danhgiananglucday1.controller;

import com.example.danhgiananglucday1.entity.Spacecraft;
import com.example.danhgiananglucday1.service.SpacecraftService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class SpacecraftController {
    @Autowired
    private SpacecraftService service;
    @GetMapping("/")
    public String list(
            @RequestParam(defaultValue = "") String keyword,
            @PageableDefault(size = 5) Pageable pageable,
            Model model) {
        Page<Spacecraft> page = keyword.isEmpty()
                ? service.getAll(pageable)
                : service.search(keyword, pageable);

        model.addAttribute("page", page);
        model.addAttribute("keyword", keyword);
        return "list";
    }
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("spacecraft", new Spacecraft());
        return "form";
    }
    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute Spacecraft spacecraft,
            BindingResult result) {
        if (result.hasErrors()) {
            return "form";
        }
        service.save(spacecraft);
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("spacecraft", service.findById(id));
        return "form";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }
}
