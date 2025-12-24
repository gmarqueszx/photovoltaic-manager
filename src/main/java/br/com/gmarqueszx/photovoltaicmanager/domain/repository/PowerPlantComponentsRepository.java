package br.com.gmarqueszx.photovoltaicmanager.domain.repository;

import br.com.gmarqueszx.photovoltaicmanager.domain.model.PowerPlantComponents;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PowerPlantComponentsRepository extends JpaRepository<PowerPlantComponents, Long> {
}
