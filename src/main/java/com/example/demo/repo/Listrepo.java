package com.example.demo.repo;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.CList;

@Repository
public interface Listrepo extends JpaRepository<CList, Integer> {

}
