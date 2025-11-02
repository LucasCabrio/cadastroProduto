package org.example.controller;

import org.example.model.Endereco;
import org.example.service.CepService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cep")
public class CepController {

    private final CepService service;

    public CepController(CepService service) {
        this.service = service;
    }

    @GetMapping("/{cep}")
    public ResponseEntity<?> buscar(@PathVariable String cep) {
        String digits = cep.replaceAll("\\D", "");
        if (!digits.matches("\\d{8}")) {
            return ResponseEntity.badRequest().body("CEP inválido. Use 8 dígitos.");
        }

        Endereco e = service.buscarEnderecoPorCep(digits);
        if (e == null) {
            return ResponseEntity.status(502).body("Falha ao consultar ViaCEP.");
        }

        boolean vazio = (e.getLogradouro() == null && e.getLocalidade() == null && e.getUf() == null);
        if (vazio) {
            return ResponseEntity.status(404).body("CEP não encontrado.");
        }

        if (e.getCep() == null && digits.length() == 8) {
            e.setCep(digits.substring(0,5) + "-" + digits.substring(5));
        }

        return ResponseEntity.ok(e);
    }
}
