package com.oracleOneG9.cineQuotes.controller;

import com.oracleOneG9.cineQuotes.DTO.SerieDTO;
import com.oracleOneG9.cineQuotes.model.Serie;
import com.oracleOneG9.cineQuotes.service.SerieService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/series")
public class SerieController {

    private final SerieService service;

    public SerieController(SerieService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<SerieDTO> createSerie(@RequestBody SerieDTO serieDto, UriComponentsBuilder ucb) {
        Serie newSerie = service.createSerie(serieDto);

        URI location = ucb
                .path("serie/{id}")
                .buildAndExpand(newSerie.getId())
                .toUri();

        return ResponseEntity.created(location).body(
                new SerieDTO(
                        newSerie.getTitulo(),
                        newSerie.getPoster(),
                        newSerie.getFrase(),
                        newSerie.getPersonagem()
                )
        );
    }

    @GetMapping("/frases")
    public ResponseEntity<SerieDTO> getFrase() {

        Serie serieRandom = service.getFrase();

        return ResponseEntity.ok(new SerieDTO(
                serieRandom.getTitulo(),
                serieRandom.getPoster(),
                serieRandom.getFrase(),
                serieRandom.getPersonagem()
        ));
    }
}
