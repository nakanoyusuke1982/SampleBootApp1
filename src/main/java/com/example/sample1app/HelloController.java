package com.example.sample1app;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.example.sample1app.repositories.PersonRepository;

import jakarta.transaction.Transactional;

@Controller
public class HelloController {
// このHelloControllerクラスは、ブラウザから「/」（ルートURL）にアクセスがあった時に、
// （「@ControllerがMVCのC（コントローラクラス）である事を示している」）
// ・PersonRepositoryから人のデータを取り出し（MVCのM）
// ・それをIndex.htmlに渡して表示する（MVCのV）という役割を担っている

        @Autowired
        PersonRepository repository;
        // @Autowired：Springが自動的に PersonRepository のインスタンスを注入（＝自動的に用意して渡す）します。
        @RequestMapping("/")
        public ModelAndView index(@ModelAttribute("formModel")Person Person, ModelAndView mav) {
            mav.setViewName("index");
            mav.addObject("title", "Hello page.");
            // 変数titleに"Hello page."をセット
            mav.addObject("msg","this is JPA sample data.");
            // 変数msgにメッセージをセット
            List<Person> list = repository.findAll();
            mav.addObject("data", list);
            // そのデータをHTMLに渡す
            return mav;
        }

        @RequestMapping(value = "/", method = RequestMethod.POST)
        @Transactional
        public ModelAndView form(
            @ModelAttribute("formModel")Person Person, ModelAndView mav) {
                repository.saveAndFlush(Person);
                return new ModelAndView("redirect:/");
            }
    
    } 
