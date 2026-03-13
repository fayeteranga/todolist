package com.faye.todolist;

import java.util.List;

public interface IntefaceTache {
    boolean sauvegarde(Tache newTask);
    Tache one(Long id);
    List<Tache> all();
    boolean delete(Long id);
}