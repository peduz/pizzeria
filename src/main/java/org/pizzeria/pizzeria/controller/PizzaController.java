package org.pizzeria.pizzeria.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.pizzeria.pizzeria.model.Pizza;
import org.pizzeria.pizzeria.repository.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/pizza")
public class PizzaController {

    @Autowired
    private PizzaRepository pizzaRepository;

    @GetMapping("/")
    public String index(@RequestParam(name = "keyword", required = false) String keyword, Model model) {
        List<Pizza> pizze = new ArrayList<>();
        if (keyword != null && !keyword.isBlank()) {
            pizze = pizzaRepository.findByNomeContainingIgnoreCase(keyword);
        } else {
            pizze = pizzaRepository.findAll();
        }
        model.addAttribute("pizze", pizze);
        return "pizza/index";
    }

    @GetMapping("/show/{id}")
    public String show(@PathVariable("id") Integer id, Model model) {

        Optional<Pizza> pizzaOpt = pizzaRepository.findById(id);

        if (pizzaOpt.isPresent()) {
            //la pizza con id esiste
            Pizza pizza = pizzaOpt.get();
            model.addAttribute("pizza", pizza);

        }
        return "pizza/show";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {

        pizzaRepository.deleteById(id);

        return "redirect:/pizza/";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("pizza", new Pizza());
        return "pizza/create";
    }

    @PostMapping("/create")
    public String store(@Valid @ModelAttribute("pizza") Pizza pizza, BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "pizza/create";
        }

        pizzaRepository.save(pizza);
        return "redirect:/pizza/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, Model model) {

        Optional<Pizza> pizzaOpt = pizzaRepository.findById(id);

        if (pizzaOpt.isPresent()) {
            //la pizza con id esiste
            Pizza pizza = pizzaOpt.get();
            model.addAttribute("pizza", pizza);

        }
        return "pizza/edit";
    }

    @PostMapping("/edit/{id}")
    public String postMethodName(@Valid @ModelAttribute("pizza") Pizza pizza, BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "pizza/create";
        }

        pizzaRepository.save(pizza);
        return "redirect:/pizza/";
    }

}
