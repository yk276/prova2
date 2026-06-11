package br.com.senac.prova2_api.services;

import br.com.senac.prova2_api.dtos.ProvasFiltroDto;
import br.com.senac.prova2_api.dtos.ProvasRequestDto;
import br.com.senac.prova2_api.entidades.Provas;
import br.com.senac.prova2_api.repositorios.ProvasRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProvasService {

    private ProvasRepositorio provasRepositorio;

    public ProvasService(ProvasRepositorio provasRepositorio) {
        this.provasRepositorio = provasRepositorio;
    }

    public List<Provas> listar (ProvasFiltroDto filtro ){
        if(filtro.getTitulo() != null) {
            return provasRepositorio.findByTituloContaining(filtro.getTitulo());
        }

        return provasRepositorio.findAll();
    }

    public Provas atualizar(Long id, ProvasRequestDto provas){
        if(provasRepositorio.existsById(id)){
            Provas provasPersist = this.provasRequestDTOParaProvas(provas);
            provasPersist.setId(id);

            return provasRepositorio.save(provasPersist);
        }

        throw new RuntimeException("Prova não encontrada");
    }

    public Provas criar(ProvasRequestDto prova){
        Provas provasPersist = this.provasRequestDTOParaProvas(prova);

        return provasRepositorio.save(provasPersist);
    }

    public void deletar(Long id){
        if(provasRepositorio.existsById(id)){
            provasRepositorio.deleteById(id);
        }

        throw new RuntimeException("Prova não econtrada");
    }

    private Provas provasRequestDTOParaProvas(ProvasRequestDto entrada){
        Provas saida = new Provas();
        saida.setTitulo(entrada.getTitulo());
        saida.setMateria(entrada.getMateria());
        saida.setData(entrada.getData());
        return saida;
    }


}
