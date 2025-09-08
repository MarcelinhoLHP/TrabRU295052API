package com.example.Apirest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Apirest.model.Contato;

@Repository
public interface ContatoRepository  extends JpaRepository <Contato, Long>{

}
