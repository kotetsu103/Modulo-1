package com.taller_modulo_1.repository;

import com.taller_modulo_1.models.HomeCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HomeCategoryRepository extends JpaRepository<HomeCategory, Long> {
}
