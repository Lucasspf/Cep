package com.CEP.demo.service;

import com.CEP.demo.http.ConsumoApi;

import com.CEP.demo.model.Cep;
import com.CEP.demo.util.ConversorDados;
import org.springframework.stereotype.Service;

@Service
public class CepService {
    private final ConsumoApi consumoApi;
    private final ConversorDados converter;

    public CepService(ConsumoApi consumoApi, ConversorDados converter) {
        this.consumoApi = consumoApi;
        this.converter = converter;
    }

   public Cep obterCep(String cep) {
        String endereco = "https://viacep.com.br/ws/" + cep + "/json/";
        String json = consumoApi.obterCep(endereco);
        if (json.isEmpty()) {
            throw new RuntimeException("erro");
        }
        Cep cepConvertido = converter.obterCep(json,Cep.class);
       if (cepConvertido.erro() != null && cepConvertido.erro()) {
           throw new RuntimeException("invalido");
       }
        return cepConvertido;
   }
}
