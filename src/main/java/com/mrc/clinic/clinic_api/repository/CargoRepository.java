package com.mrc.clinic.clinic_api.repository;

import com.mrc.clinic.clinic_api.entity.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface CargoRepository extends JpaRepository<Cargo, Long> {

}
