package com.eblock.challenge.repository;

import com.eblock.challenge.domain.Model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface ModelRepository extends Repository<Model, String>, JpaRepository<Model, String> {
}
