package com.oracleOneG9.cineQuotes.repository;

import com.oracleOneG9.cineQuotes.model.Serie;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface SerieRepository extends JpaRepository<Serie, Long> {

    @Query(value = "SELECT e FROM Serie e ORDER BY FUNCTION('RANDOM')")
    List<Serie> getRandomSeries(Pageable pageable);
}
