package com.example.many_one.serviceImpl;

import com.example.many_one.model.Alumno;
import com.example.many_one.repository.AlumnoRepository;
import com.example.many_one.service.AlumnoService;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class AlumnoServiceImpl implements AlumnoService {
    final AlumnoRepository alumnoRepository;

    public AlumnoServiceImpl(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    @Override
    public Alumno create(Alumno alumno) {
        return alumnoRepository.save(alumno);
    }

    @Override
    public Alumno update(Alumno alumno) {
        return alumnoRepository.save(alumno);
    }

    @Override
    public Optional<Alumno> read(Long aLong) {
        return alumnoRepository.findById(aLong);
    }

    @Override
    public void delete(Long aLong) {
        alumnoRepository.deleteById(aLong);
    }

    @Override
    public Iterable<Alumno> readAll() {
        return alumnoRepository.findAll();
    }
}
