package com.example.api.bd.service;

import com.example.api.bd.dto.AlumnoCreateRequest;
import com.example.api.bd.dto.AlumnoResponse;
import com.example.api.bd.model.Alumno;
import com.example.api.bd.repository.AlumnoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class AlumnoService {

    private  final AlumnoRepository repository;

    public AlumnoService(AlumnoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public AlumnoResponse crear(AlumnoCreateRequest request){
        Alumno a = new Alumno(request.nombre(), request.edad());
        Alumno saved = repository.save(a);

        return  new AlumnoResponse(saved.getId(),saved.getNombre(), saved.getEdad());
    }


    public List<AlumnoResponse> listar(){
        return repository.findAll()
                .stream()
                .map(a -> new AlumnoResponse(a.getId(), a.getNombre(),a.getEdad()))
                .toList();
    }


    public AlumnoResponse obtener(UUID id){
        Alumno alumno = repository.findById(id).orElseThrow();
        return new AlumnoResponse(
                alumno.getId(),
                alumno.getNombre(),
                alumno.getEdad()
        );
    }

    public AlumnoResponse actualizar(UUID id, AlumnoCreateRequest request){
        Alumno alumno = repository.findById(id).orElseThrow(() -> new RuntimeException("Alumno no existe"));
        alumno.setNombre(request.nombre());
        alumno.setEdad(request.edad());

        Alumno alumnoActualizado = repository.save(alumno);
        return new AlumnoResponse(
                alumnoActualizado.getId(),
                alumnoActualizado.getNombre(),
                alumnoActualizado.getEdad()
        );

    }

    public AlumnoResponse eliminar(UUID id){

        Alumno alumno = repository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Alumno no existe"));

        repository.deleteById(id);
        return new AlumnoResponse(
                alumno.getId(),
                alumno.getNombre(),
                alumno.getEdad()
        );
    }
}
