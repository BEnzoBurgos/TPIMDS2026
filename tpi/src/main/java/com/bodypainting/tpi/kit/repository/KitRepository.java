package com.bodypainting.tpi.kit.repository;

import com.bodypainting.tpi.kit.model.Kit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KitRepository extends JpaRepository<Kit, Long> {
}
