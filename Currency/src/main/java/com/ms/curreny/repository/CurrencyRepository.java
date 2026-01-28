package com.ms.curreny.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ms.curreny.model.CurrencyConversion;

@Repository

public interface CurrencyRepository extends JpaRepository<CurrencyConversion, Long>{

}
