package br.com.senac.prova2_api.controllers;

import br.com.senac.prova2_api.dtos.ProvasFiltroDto;
import br.com.senac.prova2_api.dtos.ProvasRequestDto;
import br.com.senac.prova2_api.entidades.Provas;
import br.com.senac.prova2_api.services.ProvasService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/prova")
public class ProvasController {

    private ProvasService provasService;

    public ProvasController(ProvasService provasService) {
        this.provasService = provasService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Provas>> listar(ProvasFiltroDto filtro) {
        return ResponseEntity
                .ok(provasService.listar(filtro));
    }

    @PostMapping("/criar")
    public ResponseEntity<Provas> criar(
            @RequestBody ProvasRequestDto prova) {
        try {
            return ResponseEntity.ok(provasService.criar(prova));
        } catch (Exception e ) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Provas> atualizar(
            @RequestBody ProvasRequestDto prova,
            @PathVariable Long id) {

        try {
            return ResponseEntity.ok(provasService.atualizar(id, prova));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }

    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id) {
        try {
            provasService.deletar(id);
            return ResponseEntity.ok(null);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }


    }
}
