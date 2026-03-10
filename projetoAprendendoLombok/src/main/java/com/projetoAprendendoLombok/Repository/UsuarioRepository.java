package com.projetoAprendendoLombok.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoAprendendoLombok.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{

}
