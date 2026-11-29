package com.duoc.huerto.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.duoc.huerto.model.entities.Usuarios;

@Repository
public interface UsuariosRepository extends JpaRepository<Usuarios, Integer> {

    @Query("SELECT u FROM Usuarios u WHERE u.username = :username")
    Optional<Usuarios> findByUsername(@Param("username") String username);

    @Query("SELECT COUNT(u) > 0 FROM Usuarios u WHERE u.username = :username")
    boolean existsByUsername(@Param("username") String username);

}