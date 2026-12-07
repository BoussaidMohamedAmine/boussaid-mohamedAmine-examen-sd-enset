package com.app.beneficiaireservice.query.repositories;

import com.app.beneficiaireservice.query.entities.Benificiaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BenificiaireRepository extends JpaRepository<Benificiaire,String> {
}
