package com.example.meteorologia.controller;

import com.example.meteorologia.dto.AtualizarTemperaturaRequest;
import com.example.meteorologia.dto.RegistroMeteorologicoRequest;
import com.example.meteorologia.dto.RegistroMeteorologicoResponse;
import com.example.meteorologia.service.RegistroMeteorologicoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registros-meteorologicos")
public class RegistroMeteorologicoController {

    private final RegistroMeteorologicoService service;

    public RegistroMeteorologicoController(RegistroMeteorologicoService service) {
        this.service = service;
    }

    @GetMapping(value = "/health", produces = "application/json")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("{'application': 'Up'}");
    }

    @PostMapping
    public ResponseEntity<Void> criarRegistro(@RequestBody @Valid RegistroMeteorologicoRequest request) {
        service.criarRegistro(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<RegistroMeteorologicoResponse>> listarRegistros(Pageable pageable) {
        return ResponseEntity.ok(service.listarRegistros(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistroMeteorologicoResponse> listarRegistro(@PathVariable Long id) {
        return ResponseEntity.ok(service.listarRegistro(id));
    }

    @GetMapping("/cidade")
    public ResponseEntity<List<RegistroMeteorologicoResponse>> listarPorCidade(@RequestParam String cidade) {
        return ResponseEntity.ok(service.listarPorCidade(cidade));
    }

    @GetMapping("/pais")
    public ResponseEntity<List<RegistroMeteorologicoResponse>> listarPorPais(@RequestParam String pais) {
        return ResponseEntity.ok(service.listarPorPais(pais));
    }

    @GetMapping("/temperatura")
    public ResponseEntity<List<RegistroMeteorologicoResponse>> listarPorFaixaTemperatura(
            @RequestParam Double min, @RequestParam Double max) {
        return ResponseEntity.ok(service.listarPorFaixaTemperatura(min, max));
    }

    @GetMapping("/condicao")
    public ResponseEntity<List<RegistroMeteorologicoResponse>> listarPorCondicao(@RequestParam String condicaoClima) {
        return ResponseEntity.ok(service.listarPorCondicao(condicaoClima));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizarRegistro(@PathVariable Long id,
                                                   @RequestBody @Valid RegistroMeteorologicoRequest request) {
        service.atualizarRegistro(id, request);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> atualizarTemperatura(@PathVariable Long id,
                                                      @RequestBody AtualizarTemperaturaRequest request) {
        service.atualizarTemperatura(id, request);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerRegistro(@PathVariable Long id) {
        service.removerRegistro(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
