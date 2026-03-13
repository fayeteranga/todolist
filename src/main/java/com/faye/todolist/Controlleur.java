package com.faye.todolist;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class Controlleur {
    @Autowired IntefaceTache service;
    @GetMapping("")
    private String home(Model model){
        return "home";
    }

    @GetMapping("newtask")
    private String add(Model model){
        Tache tache = Tache.builder().build();
        model.addAttribute("tache", tache);
        model.addAttribute("type", "add");
        return "newtask";
    }
    @PostMapping("savetask")
    private String save(@ModelAttribute("tache") Tache tache, Model model){
        boolean result = service.sauvegarde(tache);
        if (result)
            return "redirect:/alltask";
        boolean erreur = true;
        model.addAttribute("erreur", true);
        return "redirect:/newtask";
    }

    @GetMapping("details/{id}")
    private String one(Model model, @PathVariable Long id){
        Tache tache = service.one(id);
        model.addAttribute("tache", tache);
        return "detailstask";
    }
    @GetMapping("alltask")
    private String all(Model model){
        List<Tache> taches = service.all();
        model.addAttribute("taches", taches);
        return "alltask";
    }

    @GetMapping("supprime/{id}")
    private String delete(Model model, @PathVariable Long id){
        boolean result = service.delete(id);
        if (result)
            return "redirect:/alltask";
        model.addAttribute("erreur", true);
        return "redirect:/details/"+id;
    }
    @GetMapping("update/{id}")
    private String updade(Model model, @PathVariable Long id){
        Tache tache = service.one(id);
        model.addAttribute("tache", tache);
        model.addAttribute("type", "update");
        return "newtask";
    }
}
