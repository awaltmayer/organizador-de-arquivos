package com.organizador.service;

import com.organizador.model.Arquivo;

import java.util.Map;

/**
 * Responsável por classificar um arquivo e decidir
 * em qual pasta ele deve ser movido.
 */
public class Classificador {

    private final Map<String, String> regras;

    public Classificador(Map<String, String> regras) {
        this.regras = regras;
    }

    /**
     * Retorna o nome da pasta de destino para o arquivo.
     * Se não houver regra configurada, vai para "Outros".
     */
    public String classificar(Arquivo arquivo) {
        String extensao = arquivo.getExtensao();
        return regras.getOrDefault(extensao, "Outros");
    }
}