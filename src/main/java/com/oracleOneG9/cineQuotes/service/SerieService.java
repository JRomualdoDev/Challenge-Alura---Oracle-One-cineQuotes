package com.oracleOneG9.cineQuotes.service;

import com.oracleOneG9.cineQuotes.DTO.SerieDTO;
import com.oracleOneG9.cineQuotes.model.Serie;
import com.oracleOneG9.cineQuotes.repository.SerieRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class SerieService {

    private final SerieRepository repository;

    public SerieService(SerieRepository repository) {
        this.repository = repository;
    }

    public Serie createSerie(SerieDTO serieDto) {

        Serie serie = new Serie(
                serieDto.titulo(),
                serieDto.poster(),
                serieDto.frase(),
                serieDto.personagem()
        );

        return repository.save(serie);
    }

    public Serie getFrase() {

        return repository.getRandomSeries(PageRequest.of(0,1))
                .stream()
                .findFirst()
                .orElse(null);
    }
}
