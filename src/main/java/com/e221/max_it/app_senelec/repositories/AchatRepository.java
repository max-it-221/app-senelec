package com.e221.max_it.app_senelec.repositories;

import com.e221.max_it.app_senelec.entities.Achat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AchatRepository extends JpaRepository<Achat,Long> {
}
