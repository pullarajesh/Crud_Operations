package com.spring.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring.dto.LightDto;
import com.spring.service.LightService;

import jakarta.validation.Valid;

@RestController
public class LightController {

	@Autowired
	private LightService service;
	
	@PostMapping("/save")
	public ResponseEntity<LightDto> save(@RequestBody @Valid LightDto lDto){
		LightDto data=service.save(lDto);
		return new ResponseEntity<LightDto>(data,HttpStatus.CREATED);
	}

//	@GetMapping("/lights")
//    public Page<LightDto> getLights(@RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "2") int size){
//            
//		  Pageable pageable = PageRequest.of(page, size);
//	        return service.findAll(pageable);
//    }	
	@GetMapping("/lights")
	public Page<LightDto> getLights(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "2") int size){
		Pageable pageable=PageRequest.of(page, size);
		return service.findAll(pageable);
	}
	@GetMapping("/getById/{id}")
	public ResponseEntity<LightDto> getById(@PathVariable Integer id) {
		LightDto ids=service.getById(id);
		return new ResponseEntity<LightDto>(ids,HttpStatus.OK);
	}
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<LightDto> deleteById(@PathVariable Integer id){
		LightDto ids=service.deleteById(id);
		return new ResponseEntity<LightDto>(ids,HttpStatus.OK);
	}
	
	
}
