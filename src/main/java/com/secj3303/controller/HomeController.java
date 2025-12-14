package com.secj3303.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.secj3303.model.Person;

@Controller
public class HomeController {

    // Task 1: ${}
    @RequestMapping("/bmi")
    public String bmi(Model model) {

        model.addAttribute("name", "Nur Aisha");
        model.addAttribute("age", 23);
        model.addAttribute("bmi", 22.5);
        model.addAttribute("category", "Normal");
        model.addAttribute("status", "Maintain / reduce weight carefully");

        return "bmi";
    }

    // Task 2–5
    @RequestMapping("/bmi/result")
    public String bmiResult(Model model) {

        Person person = new Person(
                "Nur Aisha",
                23,
                22.5,
                "Normal",
                "Maintain / reduce weight carefully"
        );

        model.addAttribute("person", person);
        return "bmi_result";
    }
}
