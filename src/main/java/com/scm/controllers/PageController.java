package com.scm.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.scm.entities.User;
import com.scm.forms.UserForm;
import com.scm.helpers.Message;
import com.scm.helpers.MessageType;
import com.scm.services.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class PageController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    // home route
    // @RequestMapping("/home")
    // public String home(Model model) {
    // System.out.println("Home page handler");
    // // Sending data to view
    // model.addAttribute("name", "SubString Technologies");
    // model.addAttribute("myWebsite", "Developinger.in");
    // model.addAttribute("myProject", "Smart Contact Manager");
    // model.addAttribute("githubRepo", "https://github.com/sandeepkumar-dev");
    // return "home";
    // }
    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("page", "home");
        return "home";
    }

    // about route
    // @RequestMapping("/about")
    // public String aboutpage() {
    // System.out.println("About page loading");
    // return "about";
    // }
    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("page", "about");
        return "about";
    }

    // services route
    // @RequestMapping("/services")
    // public String servicespage() {
    // System.out.println("Services page loading");
    // return "services";
    // }
    @GetMapping("/services")
    public String services(Model model) {
        model.addAttribute("page", "services");
        return "services";
    }

    // contact route
    // @GetMapping("/contact")
    // public String contact() {
    // return new String("contact");
    // }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("page", "contact");
        return "contact";
    }

    // this is showing lgoinpage
    // login route
    @GetMapping("/login")
    public String login() {
        return new String("login");
    }

    // Registraion page
    // signup route
    @GetMapping("/register")
    public String register(Model model) {
        UserForm userForm = new UserForm();
        // we can also add default data
        // userForm.setName("Sandeep Kumar");
        // userForm.setAbout("This is about : Write Something here");
        model.addAttribute("userForm", userForm);
        return "register";
    }

    // processing register
    @RequestMapping(value = "/do-register", method = RequestMethod.POST)
    public String processRegister(
            @Valid @ModelAttribute UserForm userForm, BindingResult rBindingResult, HttpSession session) {
        System.out.println("Processing registration");
        // fetch form data
        // UserForm
        System.out.println(userForm);
        // valifdate form data
        if (rBindingResult.hasErrors()) {
            return "register";
        }

        // save to database

        // userservice

        // UserForm---->User
        // User user = User.builder()
        // .name(userForm.getName())
        // .email(userForm.getEmail())
        // .password(userForm.getPassword())
        // .about(userForm.getAbout())
        // .phoneNumber(userForm.getPhoneNumber())
        // .profilePic("https://developinger.in/images/logo.png")
        // .build();

        User user = new User();
        user.setName(userForm.getName());
        user.setEmail(userForm.getEmail());
        user.setPassword(userForm.getPassword());
        user.setAbout(userForm.getAbout());
        user.setPhoneNumber(userForm.getPhoneNumber());
        user.setEnabled(false);
        // user.setProfilePic(null);
        user.setProfilePic("https://developinger.in/images/logo.png");

        User saveUser = userService.saveUser(user);

        System.out.println("User Saved");

        // meassage= "Registration Successful"
        // add the message

        Message message = Message.builder().content("Registration Successful").type(MessageType.green).build();

        session.setAttribute("message", message);

        // redirect login page
        return "redirect:/register";
    }
}
