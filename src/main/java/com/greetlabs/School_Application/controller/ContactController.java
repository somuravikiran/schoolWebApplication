package com.greetlabs.School_Application.controller;

import org.springframework.ui.Model;
import com.greetlabs.School_Application.model.Contact;
import com.greetlabs.School_Application.service.ContactService;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import static org.springframework.web.bind.annotation.RequestMethod.POST;

@Controller
public class ContactController {

    private static Logger log=LoggerFactory.getLogger(ContactController.class);

    private final ContactService contactService;

    @Autowired
    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/contact")
    public String displayContactPage(Model model){
        model.addAttribute("contact",new Contact());
        return "contact.html";
    }

//    @PostMapping("/saveMsg")
//    public ModelAndView saveMessage(@RequestParam String name, @RequestParam String mobileNum,
//                                    @RequestParam String email, @RequestParam String subject,
//                                    @RequestParam String message){
//        log.info("Name : "+name);
//        log.info("Phone Number : "+mobileNum);
//        log.info("Subject : "+subject);
//        log.info("Email : "+email);
//        log.info("Message : "+message);
//        return new ModelAndView("redirect:/contact");
//    }

    @RequestMapping(value="/saveMsg", method = POST)
    public ModelAndView saveMessage(@ModelAttribute Contact contact){
        log.info("Saving: {}", contact.getName());
        contactService.saveMessageDetails(contact);
        return new ModelAndView("redirect:/contact");
    }
}
