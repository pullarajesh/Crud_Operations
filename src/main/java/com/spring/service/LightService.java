package com.spring.service;

import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.spring.dto.LightDto;
import com.spring.entity.Light;
import com.spring.exception.CustomExceptions;
import com.spring.repository.ILightRepository;

@Service
public class LightService {

	@Autowired
	private ILightRepository repo;
	
	public Light convertLightDtoToLight(LightDto lightDto) {
		Light l=new Light();
		
		l.setFirstName(lightDto.getFirstName()+" "+lightDto.getSecondName());
		l.setQuantity(lightDto.getQuantity());
		l.setAddress(lightDto.getAddress());
		l.setPrice(lightDto.getPrice());
		
		return l;
	}
	
	public LightDto convertLightToLightDto(Light light) {
		LightDto lDto=new LightDto();
		
		String[] sp=light.getFirstName().split(" ");
		
		lDto.setFirstName(sp[0]);
		lDto.setSecondName(sp.length>1 ? sp[1]:"");
		lDto.setQuantity(light.getQuantity());
		lDto.setAddress(light.getAddress());
		lDto.setPrice(light.getPrice());
		
		return lDto;
	}
	
	public LightDto save(LightDto lightDto) {
		Light l=convertLightDtoToLight(lightDto);
		
		Light lData=repo.save(l);
		
		return convertLightToLightDto(lData);
	}
//	public Page<LightDto> findAll(Pageable pageable) {
//	    return repo.findAll(pageable)
//	               .map(this::convertLightToLightDto);
//	}
	
	public Page<LightDto> findAll(Pageable pageable){
		return repo.findAll(pageable).map(t->convertLightToLightDto(t));
	}
	
	
	public LightDto getById(Integer id) {
		Optional<Light> l=repo.findById(id);
		if(l.isPresent()) {
			Light lDta=l.get();
			return convertLightToLightDto(lDta);
		}else {
			CustomExceptions ex=new CustomExceptions("this id is not found");
			throw ex;
		}
	}
	public LightDto deleteById(Integer id) {
		Optional<Light> l=repo.findById(id);
		if(l.isPresent()) {
			Light lData=l.get();
			repo.deleteById(id);
			return convertLightToLightDto(lData);
		}else {
			CustomExceptions ex=new CustomExceptions("this id is not found");
			throw ex;
		}
	}
	
	
	
}
