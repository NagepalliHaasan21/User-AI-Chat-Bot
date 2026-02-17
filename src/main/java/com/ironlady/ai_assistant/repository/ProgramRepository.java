package com.ironlady.ai_assistant.repository;

import com.ironlady.ai_assistant.entity.Program;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProgramRepository extends JpaRepository<Program, Long> {
    List<Program> findByLevel(String level);
}
