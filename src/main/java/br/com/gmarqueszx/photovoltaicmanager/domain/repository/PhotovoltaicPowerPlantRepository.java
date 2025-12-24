package br.com.gmarqueszx.photovoltaicmanager.domain.repository;

import br.com.gmarqueszx.photovoltaicmanager.domain.model.PhotovoltaicPowerPlant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhotovoltaicPowerPlantRepository extends JpaRepository<PhotovoltaicPowerPlant, Long> {
}
