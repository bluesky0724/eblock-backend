package com.eblock.challenge.repository;

import com.eblock.challenge.domain.Make;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface MakeRepository extends Repository<Make, String>, JpaRepository<Make, String> {
}
