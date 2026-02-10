package com.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.entity.Light;

public interface ILightRepository extends JpaRepository<Light, Integer>{

}
