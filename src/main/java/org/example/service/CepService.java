package org.example.service;

import org.example.model.Endereco;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class CepService {
    private static final String BASE_URL = "https://viacep.com.br/ws/";

    public Endereco buscarEnderecoPorCep(String cep) {
        String digits = cep == null ? "" : cep.replaceAll("\\D", "");
        if (!digits.matches("\\d{8}")) return null;

        String url = BASE_URL + digits + "/json/";
        try {
            RestTemplate rt = new RestTemplate();
            return rt.getForObject(url, Endereco.class);
        } catch (RestClientException e) {
            return null;
        }
    }
}
