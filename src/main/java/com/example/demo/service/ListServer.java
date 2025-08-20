package com.example.demo.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.CList;

@Service
public class ListServer {
  List<CList> lists = Arrays.asList(
      new CList(1, "abc", 50),
      new CList(2, "cde", 60),
      new CList(3, "fgh", 70));

  public List<CList> serveLists() {
    return lists;
  }

}
