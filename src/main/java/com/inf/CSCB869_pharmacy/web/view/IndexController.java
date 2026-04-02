package com.inf.CSCB869_pharmacy.web.view;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
@RequiredArgsConstructor
public class IndexController {

    @GetMapping("/")
    public String getIndex(Model model){
        final String welcomeMessage = "Welcome to our digital pharmacy!";
        model.addAttribute("welcome", welcomeMessage);
        return "index";
    }
}