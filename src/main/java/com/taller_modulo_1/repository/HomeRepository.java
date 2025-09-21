package com.taller_modulo_1.repository;

import com.taller_modulo_1.models.Home;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HomeRepository extends JpaRepository<Home, Long> {
}
