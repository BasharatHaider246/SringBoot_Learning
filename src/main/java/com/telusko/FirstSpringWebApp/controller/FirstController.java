package com.telusko.FirstSpringWebApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class FirstController {
    @RequestMapping(   "/welcome")
    public ModelAndView displaySomeResponse(){
        ModelAndView mav = new ModelAndView();
        mav.addObject("message","Welcome to Our First Spring MVC Application");
        mav.setViewName("index");
        return mav;
    }

    @GetMapping("/welcome2")
    public ModelAndView displaySomeResponse2(){
        ModelAndView mav = new ModelAndView();
        mav.addObject("message","Hello, this is the second welcome message from our Spring MVC Application");
        mav.setViewName("index");
        return mav;
    }
}
