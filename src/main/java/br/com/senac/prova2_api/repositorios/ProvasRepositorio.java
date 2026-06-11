package br.com.senac.prova2_api.repositorios;

import br.com.senac.prova2_api.entidades.Provas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface ProvasRepositorio extends JpaRepository<Provas, Long> {

    List<Provas> findByTituloContaining(String titulo);

}
