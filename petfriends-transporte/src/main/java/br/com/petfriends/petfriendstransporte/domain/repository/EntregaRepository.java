package br.com.petfriends.petfriendstransporte.domain.repository;

import br.com.petfriends.petfriendstransporte.domain.entity.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntregaRepository extends JpaRepository<Entrega, Long> {
}