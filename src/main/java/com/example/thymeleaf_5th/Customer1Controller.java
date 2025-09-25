package com.example.thymeleaf_5th;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class Customer1Controller {

    @Autowired
    private Customer1Service cs;
 
     @GetMapping("/")
    public String view(){
       return "Home";
    }

    @GetMapping("/Service")
    public String admission(Model model){
        model.addAttribute("customer1", new Customer1());
        return "Service";
    }

    @PostMapping("/save")
    public String SaveData(@ModelAttribute("customer1") Customer1 c)
    {
        cs.savecustomer(c);
        return "redirect:/";
    }

    @GetMapping("/view")
    public String ViewAll(Model m)
    {
        m.addAttribute("AllData", cs.getAllCustomer());
        return "Show";
    }

    @GetMapping("/delete/{id}")
    public String Delete(@PathVariable("id") int i)
    {
       cs.DeleteDAta(i);
       return "redirect:/view";
    }

}
