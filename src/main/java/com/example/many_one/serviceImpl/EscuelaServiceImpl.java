package com.example.many_one.serviceImpl;

import com.example.many_one.model.Escuela;
import com.example.many_one.repository.EscuelaRepository;
import com.example.many_one.service.EscuelaService;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class EscuelaServiceImpl implements EscuelaService {
    final EscuelaRepository escuelaRepository;
    public EscuelaServiceImpl(EscuelaRepository escuelaRepository) {
        this.escuelaRepository = escuelaRepository;
    }

    @Override
    public Escuela create(Escuela escuela) {

        return escuelaRepository.save(escuela);
    }

    @Override
    public Escuela update(Escuela escuela) {
        return escuelaRepository.save(escuela);
    }

    @Override
    public Optional<Escuela> read(Long aLong) {
        return escuelaRepository.findById(aLong);
    }

    @Override
    public void delete(Long aLong) {
        escuelaRepository.deleteById(aLong);
    }

    @Override
    public Iterable<Escuela> readAll() {
        return escuelaRepository.findAll();
    }
}
