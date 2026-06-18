package br.com.petfriends.petfriendsalmoxarifado.domain.repository;

import br.com.petfriends.petfriendsalmoxarifado.domain.entity.Estoque;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {
}