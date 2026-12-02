package com.scet;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    // TODO: List<StudentEntity> findByName(String name);
}
