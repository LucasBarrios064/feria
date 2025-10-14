package com.proyecto.feria.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping
public class WebController {

    @Autowired(required = false)

    @GetMapping("/")
    public String menu(Model model) {
        return "menu";
    }
}