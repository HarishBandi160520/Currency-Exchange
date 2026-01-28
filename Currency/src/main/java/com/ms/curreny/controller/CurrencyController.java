package com.ms.curreny.controller;

import java.time.LocalDateTime;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ms.curreny.model.CurrencyConversion;
import com.ms.curreny.repository.CurrencyRepository;
import com.ms.curreny.service.FeignClientCode;

@RestController
@RequestMapping("/api/v1")

public class CurrencyController 
{
	@Autowired
	CurrencyRepository currencyRepository;
	@Autowired
	FeignClientCode feignClientCode;
	@GetMapping("/fromCurrency/{fromCurrency}/toCurrency/{toCurrency}/quantity/{quantity}")
	public ResponseEntity<CurrencyConversion> calulateCurrencyConversion(@PathVariable String fromCurrency,@PathVariable String toCurrency,@PathVariable int quantity) {
		double coversionMultiple =87.3;
		double toatalCaluculationAmount =coversionMultiple*quantity;
		
		CurrencyConversion currencyConversion = new CurrencyConversion();
		currencyConversion.setFromCurrency(fromCurrency);
		currencyConversion.setToCurrency(toCurrency);
		currencyConversion.setQuantity(quantity);
		currencyConversion.setTotalCalculatedAmount(toatalCaluculationAmount);
		currencyConversion.setConversionMultiple(coversionMultiple);
		currencyConversion.setLocalDateTime(LocalDateTime.now());
		
		currencyRepository.save(currencyConversion);
		
		return ResponseEntity.status(HttpStatus.SC_OK)
							 .header("status", "Data saved successfully")
							 .body(currencyConversion);
		
		
	} 
	
	

}
