package com.example.ePawsApi.repositories;

import com.example.ePawsApi.models.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Integer> {
    List<Animal> findByOrganizacionIdOrganizacion(Integer idOrganizacion);
    List<Animal> findByEstado(Animal.EstadoAnimal estado);
    List<Animal> findByEspecie(Animal.Especie especie);
    List<Animal> findByNombreContaining(String nombre);
    List<Animal> findByEstadoAndEspecie(Animal.EstadoAnimal estado, Animal.Especie especie);
}
