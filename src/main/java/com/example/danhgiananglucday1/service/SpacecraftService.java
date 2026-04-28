package com.example.danhgiananglucday1.service;


import com.example.danhgiananglucday1.entity.Spacecraft;
import com.example.danhgiananglucday1.repository.SpacecraftRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SpacecraftService {
    @Autowired
    private SpacecraftRepository spacecraftRepository;
    public Page<Spacecraft> getAll(Pageable pageable){
        return spacecraftRepository.findAll(pageable);
    }
    public Page<Spacecraft> search(String keyword, Pageable pageable){
        return spacecraftRepository.findByNameContainingIgnoreCaseOrSeriesContainingIgnoreCase(keyword, keyword, pageable);
    }
    public Spacecraft save(Spacecraft spacecraft){
        return spacecraftRepository.save(spacecraft);
    }
    public Spacecraft findById(Long id){
        return spacecraftRepository.findById(id).orElseThrow();
    }
    public void delete(Long id){
        spacecraftRepository.deleteById(id);
    }
}
