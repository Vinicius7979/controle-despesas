package br.gov.am.manaus.vinicius.controle_despesas.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class ResponseApi {

    public static ResponseEntity<Object> crudResponse(TipoResponse tipoResponse, String mensagem, HttpStatus status, Object dados, URI path) {
        Map<String, Object> map = new HashMap<>();
        map.put("tipo",  tipoResponse);
        map.put("mensagem", mensagem);
        map.put("status", status);
        map.put("instante", LocalDateTime.now());
        if (path != null) {
            map.put("path", path);
        }
        if (dados != null) {
            map.put("dados", dados);
        } else {
            map.put("dados", null);
        }
        return new ResponseEntity<>(map, status);
    }

    public static ResponseEntity<Object> erroResponse(TipoResponse tipoResponse, String mensagem, HttpStatus status, Object erros, String path) {
        Map<String, Object> map = new HashMap<>();
        map.put("tipo", tipoResponse);
        map.put("mensagem", mensagem);
        map.put("status", status);;
        map.put("instante", LocalDateTime.now());
        if (erros == null) {
            map.put("erros", null);
        }else{
            map.put("erros", erros);
        }
        if (path != null) {
            map.put("path", path);
        }
        return new ResponseEntity<>(map, status);
    }
}
