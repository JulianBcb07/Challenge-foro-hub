package com.julianB.forohub.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import com.julianB.forohub.models.Topico;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
}
