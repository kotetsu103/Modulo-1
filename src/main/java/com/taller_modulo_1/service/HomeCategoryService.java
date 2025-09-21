package com.taller_modulo_1.service;

import com.taller_modulo_1.models.HomeCategory;
import com.taller_modulo_1.repository.HomeCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomeCategoryService {
    @Autowired
    HomeCategoryRepository homeCategoryRepository;

    public List<HomeCategory> getAllHomeCategories(){
        return homeCategoryRepository.findAll();
    }
}
