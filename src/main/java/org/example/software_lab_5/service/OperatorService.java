package org.example.software_lab_5.service;


import org.example.software_lab_5.entity.Operator;
import org.example.software_lab_5.repository.OperatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OperatorService {

    @Autowired
    private OperatorRepository repository;

    public List<Operator> findAll() {
        return repository.findAll();
    }

    public Optional<Operator> findById(Long id) {
        return repository.findById(id);
    }

    public Operator save(Operator operator) {
        return repository.save(operator);
    }
}
