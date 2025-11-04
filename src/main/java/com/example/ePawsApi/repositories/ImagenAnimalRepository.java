package com.example.ePawsApi.repositories;

import com.example.ePawsApi.models.ImagenAnimal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ImagenAnimalRepository extends JpaRepository<ImagenAnimal, Integer> {
    List<ImagenAnimal> findByAnimalIdAnimal(Integer idAnimal);
}
