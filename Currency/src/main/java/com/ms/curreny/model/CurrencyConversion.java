package com.ms.curreny.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity

public class CurrencyConversion 
{
	@Id	
	@GeneratedValue(strategy = GenerationType.AUTO)
	
	private Long id;
	@Column(name="from_currency")
	private String fromCurrency;
	@Column(name="to_currency")
	private String toCurrency;
	private double conversionMultiple;
	private int quantity;
	private double totalCalculatedAmount;
	private LocalDateTime localDateTime;
	

}
