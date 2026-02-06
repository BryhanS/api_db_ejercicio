package com.example.api.bd.controller;

import com.example.api.bd.dto.AlumnoCreateRequest;
import com.example.api.bd.dto.AlumnoResponse;
import com.example.api.bd.model.Alumno;
import com.example.api.bd.repository.AlumnoRepository;
import com.example.api.bd.service.AlumnoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/alumnos")
public class AlumnoController {
    private final AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService){
        this.alumnoService = alumnoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlumnoResponse crear(@Valid @RequestBody AlumnoCreateRequest request){
        return  alumnoService.crear(request);
    }

    @GetMapping
    public List<AlumnoResponse> listar(){
        return alumnoService.listar();
    }

    @GetMapping("/{id}")
    public AlumnoResponse obtener(@PathVariable UUID id){
        return alumnoService.obtener(id);
    }

    @PutMapping("/{id}")
    public AlumnoResponse actualizar(@PathVariable UUID id,
                                     @Valid @RequestBody AlumnoCreateRequest request){
        return alumnoService.actualizar(id,request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public AlumnoResponse eliminar(@PathVariable UUID id){
       return alumnoService.eliminar(id);
    }

}
