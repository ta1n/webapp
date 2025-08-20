package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.CList;
import com.example.demo.service.ListServer;

@RestController
public class HomeController {

  @Autowired
  ListServer service;

  @RequestMapping("/")
  public String greet() {
    return "Welcome World !";
  }

  @RequestMapping("/lists")
  public List<CList> about() {
    return service.serveLists();
  }

  @PostMapping("/addIt")
  public void addI(@RequestBody String str) {
    System.out.println(str);

  }

}
