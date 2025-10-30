package com.example.listtodo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
@RestController
public class todocontroller {
    @Autowired
    private todorepo repo;
    @GetMapping("/list")
    public List<todolist> getall(){
        return repo.findAll();
    }
    @GetMapping("/get/{id}")
    public Object getbyid(@PathVariable int id){
        if(repo.existsById(id)){
            return repo.findById(id);
        }
        else{
            return "not found";
        }
    }
    @DeleteMapping("/deleted/{id}")
    public String deleltebyid(@PathVariable int id){
        if(repo.existsById(id)){
            repo.deleteById(id);
            return "deleted successfully";
        }
        else{
            return "not found";
        }
    }
@PutMapping("/update/{id}")
public Object updatebyid( @Valid @PathVariable int id,@RequestBody todolist td ){
    if(repo.existsById(id)){
        td.setId(id);
        repo.save(td);
        return repo.findById(id);
    }
    else{
        return"not found";
    }
}
@PostMapping("/add")
public List<todolist> additem(@Valid @RequestBody todolist st){
    repo.save(st);
    return repo.findAll();
    
}}
