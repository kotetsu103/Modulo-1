package com.taller_modulo_1.service;

import com.taller_modulo_1.models.Home;
import com.taller_modulo_1.repository.HomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HomeService {

    @Autowired
    HomeRepository homeRepository;

    public Home saveHome (Home home){
        return  homeRepository.save(home);
    }

    public List<Home> geAllHomes(){
        return  homeRepository.findAll();
    }

    public Optional<Home> getHomeId(Long id){
        return  homeRepository.findById(id);
    }

    public void  deleteHome(Long id){
        homeRepository.deleteById(id);
    }

}
