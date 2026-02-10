package br.com.rherik.controllers;

import br.com.rherik.services.EscolaServices;
import br.com.rherik.model.Escola;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173", maxAge = 3600)
@RequestMapping("/escola")
public class EscolaController {
    @Autowired
    private EscolaServices service;

    @GetMapping(value = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Escola findById(@PathVariable("id") Long id){
        return service.findById(id);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Escola> findAll(){
        return service.findAll();
    }
    
    @PostMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Escola postar(@RequestBody Escola escola){
        return service.postar(escola);
    }

    @PutMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Escola atualizar(@RequestBody Escola escola){
        return service.atualizar(escola);
    }

    @DeleteMapping(value = "/{id}",
    produces = MediaType.APPLICATION_JSON_VALUE)
    public Escola deletar(@PathVariable("id") Long id){

        return service.deletar(id);
    }
}
