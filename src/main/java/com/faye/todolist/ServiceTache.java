package com.faye.todolist;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
@Slf4j
public class ServiceTache implements IntefaceTache{
    @Autowired
    TacheRepo tacheRepo;
    @Override
    public boolean sauvegarde(Tache newTask) {
        try { tacheRepo.save(newTask);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    @Override
    public Tache one(Long id) {
        return tacheRepo.findById(id).orElse(null);
    }

    @Override
    public List<Tache> all() {
        return tacheRepo.findAll();
    }
    @Override
    public boolean delete(Long id) {
        try {
            tacheRepo.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}