package com.example.sample1app;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.example.sample1app.repositories.PersonRepository;
import com.example.sample1app.Person;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;

@Controller
public class HelloController {

    @Autowired
    PersonRepository repository;

@RequestMapping(value = "/edit/{id}", method = RequestMethod.GET)
public ModelAndView edit(@ModelAttribute Person Person, @PathVariable Long id, ModelAndView mav) {
    mav.setViewName("edit");
    mav.addObject("title", "edit Person.");
    mav.addObject("msg", "Please edit Person data.");

    Optional<Person> data = repository.findById(id);
     Person result = data.orElse(new Person());
    mav.addObject("formModel", data.get());

    return mav;
}

@RequestMapping(value = "/edit", method = RequestMethod.POST)
@Transactional
public ModelAndView update(@ModelAttribute Person Person, ModelAndView mav) {
    repository.saveAndFlush(Person);
    return new ModelAndView("redirect:/");
}
}