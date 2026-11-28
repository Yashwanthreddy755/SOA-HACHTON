package com.waste.bin.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.waste.bin.entity.Bin;

public interface BinRepository extends JpaRepository<Bin, Long> {

	List<Bin> findAll();
}