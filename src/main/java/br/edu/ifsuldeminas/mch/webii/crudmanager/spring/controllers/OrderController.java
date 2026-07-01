package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Order;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.CoffeeRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.OrderRepository;
import jakarta.validation.Valid;

@Controller
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CoffeeRepository coffeeRepository;

    @GetMapping("/orders")
    public String list(Model model) {
        List<Order> orders = orderRepository.findAll();
        model.addAttribute("orders", orders);
        return "order_list";
    }

    @GetMapping("/orders/form")
    public String form(@ModelAttribute("order") Order order, Model model) {
        model.addAttribute("coffees", coffeeRepository.findAll());
        return "order_form";
    }

    @PostMapping("/orders/save")
    public String save(@Valid @ModelAttribute("order") Order order,
                       BindingResult result,
                       Model model) {

        if (result.hasErrors()) {
            model.addAttribute("coffees", coffeeRepository.findAll());
            return "order_form";
        }

        orderRepository.save(order);
        return "redirect:/orders";
    }

    @GetMapping("/orders/delete/{id}")
    public String delete(@PathVariable Integer id) {
        orderRepository.deleteById(id);
        return "redirect:/orders";
    }
}