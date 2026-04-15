package org.example.ex_04.controller;
import jakarta.validation.Valid;
import org.example.ex_04.model.dto.RegisterDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/register")
public class RegisterController {

    @GetMapping
    public String showForm(Model model) {
        model.addAttribute("user", new RegisterDTO());
        return "register";
    }

    @PostMapping
    public String register(@Valid @ModelAttribute("user") RegisterDTO dto,
                           BindingResult result) {

        if (result.hasErrors()) {
            return "register";
        }

        return "redirect:/register/success";
    }

    @GetMapping("/success")
    public String success() {
        return "success";
    }
}
