package com.example.backend.auth.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CreateTodo {
      @PostMapping("/todos")
      public String createTodo(String title){
        return title;
      }
     
}
