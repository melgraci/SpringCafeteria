package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Coffee;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.CoffeeRepository;
import jakarta.validation.Valid;

@Controller
public class CoffeeController {

    @Autowired
    private CoffeeRepository coffeeRepository;

    @GetMapping("/coffees")
    public String list(Model model) {
        List<Coffee> coffees = coffeeRepository.findAll();
        model.addAttribute("coffees", coffees);
        return "coffee_list";
    }

    @GetMapping("/coffees/form")
    public String form(@ModelAttribute("coffee") Coffee coffee) {
        return "coffee_form";
    }

    @PostMapping("/coffees/save")
    public String save(@Valid @ModelAttribute("coffee") Coffee coffee,
                       BindingResult result) {

        if (result.hasErrors())
            return "coffee_form";

        coffeeRepository.save(coffee);
        return "redirect:/coffees";
    }

    @GetMapping("/coffees/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        Optional<Coffee> coffee = coffeeRepository.findById(id);
        model.addAttribute("coffee", coffee.orElse(null));
        return "coffee_form";
    }

    @GetMapping("/coffees/delete/{id}")
    public String delete(@PathVariable Integer id) {
        coffeeRepository.deleteById(id);
        return "redirect:/coffees";
    }
}