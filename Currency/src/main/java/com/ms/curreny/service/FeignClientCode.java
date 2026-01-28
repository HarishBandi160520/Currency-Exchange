package com.ms.curreny.service;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ms.exchange.exchangeCurrency.ExchangeConversion;



@FeignClient(name="Exchange-Service")

public interface FeignClientCode {
	
	@GetMapping("/api/v1/fromCurrency/{fromCurrency}/toCurrency/{toCurrency}")
	ExchangeConversion retriveExchangeValue(@PathVariable String fromCurrency,@PathVariable String toCurrency);

	
	

}
