package com.example.danhgiananglucday1.repository;

import com.example.danhgiananglucday1.entity.Spacecraft;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpacecraftRepository extends JpaRepository<Spacecraft, Long> {
    Page<Spacecraft> findByNameContainingIgnoreCaseOrSeriesContainingIgnoreCase(String name, String series, Pageable pageable);
}
