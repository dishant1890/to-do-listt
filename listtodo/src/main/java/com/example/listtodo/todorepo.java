package com.example.listtodo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface todorepo extends JpaRepository <todolist, Integer>{
    
}
