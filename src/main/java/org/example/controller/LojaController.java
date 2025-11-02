package org.example.controller;

import org.example.model.Produto;
import org.example.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class LojaController {

    @Autowired
    private ProdutoService service;

    @GetMapping("/")
    public ModelAndView findAll() {
        ModelAndView mv = new ModelAndView("produto");
        mv.addObject("produties", service.findAll());
        return mv;
    }

    @GetMapping("/add")
    public ModelAndView add(Produto produto) {
        ModelAndView mv = new ModelAndView("produtoAdd");
        mv.addObject("produto", produto);
        return mv;
    }

    @GetMapping("/edit/{id}")
    public ModelAndView edit(@PathVariable("id") Integer id) {
        return add(service.findOne(id).orElse(new Produto()));
    }

    @PostMapping("/save")
    public String save(Produto produto, BindingResult result) {
        if (result.hasErrors()) {
            return "produtoAdd";
        }
        service.save(produto);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        service.delete(id);
        return "redirect:/";
    }
}