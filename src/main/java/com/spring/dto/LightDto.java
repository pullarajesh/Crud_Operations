package com.spring.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LightDto {

	@NotNull(message="the name must be entered")
	private String firstName;
	private String secondName;
	@Max(value = 11)
	private String quantity;
	@NotBlank(message="address must be entered")
	private String address;
	@Digits(integer = 2,fraction = 2)
	private Double price;
	
}
