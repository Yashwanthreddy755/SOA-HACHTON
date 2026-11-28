package com.waste.bin.controller;

import java.util.List;


import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.*;

import org.springframework.web.server.ResponseStatusException;

import com.waste.bin.entity.Bin;

import com.waste.bin.repository.BinRepository;





@RestController

@RequestMapping("/api/bins")

public class BinController {

    private final BinRepository repository;

    public BinController(BinRepository repository) {

        this.repository = repository;

    }

    // READ ALL

    @GetMapping

    public List<Bin> getAllBins() {

        return repository.findAll();

    }

    // READ BY ID

    @GetMapping("/{id}")

    public Bin getBin(@PathVariable Long id) {

        return repository.findById(id)

                .orElseThrow(() -> new ResponseStatusException(

                        HttpStatus.NOT_FOUND, "Bin not found"));

    }

    // CREATE

    @PostMapping

    @ResponseStatus(HttpStatus.CREATED)

    public Bin createBin(@RequestBody Bin bin) {

        bin.setId(null);

        return repository.save(bin);

    }

    // UPDATE

    @PutMapping("/{id}")

    public Bin updateBin(

            @PathVariable Long id,

            @RequestBody Bin bin) {

        Bin existing = repository.findById(id)

                .orElseThrow(() -> new ResponseStatusException(

                        HttpStatus.NOT_FOUND, "Bin not found"));

        existing.setLocation(bin.getLocation());

        existing.setFillLevel(bin.getFillLevel());

        existing.setStatus(bin.getStatus());

        return repository.save(existing);

    }

    // DELETE

    @DeleteMapping("/{id}")

    @ResponseStatus(HttpStatus.NO_CONTENT)

    public void deleteBin(@PathVariable Long id) {

        Bin existing = repository.findById(id)

                .orElseThrow(() -> new ResponseStatusException(

                        HttpStatus.NOT_FOUND, "Bin not found"));

        repository.delete(existing);

    }

}