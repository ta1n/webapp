package com.example.demo.model;

import org.springframework.stereotype.Component;

@Component
public class CList {

  public String name;
  public int id;
  public int price;

  public CList() {
  }

  public CList(int id, String name, int price) {
    this.name = name;
    this.id = id;
    this.price = price;
  }
}
