package com.organizador.model;

import java.nio.file.Path;

/**
 * Representa um arquivo encontrado na pasta monitorada.
 */
public class Arquivo {

    private final Path caminho;
    private final String nome;
    private final String extensao;

    public Arquivo(Path caminho) {
        this.caminho = caminho;
        this.nome = caminho.getFileName().toString();
        this.extensao = extrairExtensao(this.nome);
    }

    private String extrairExtensao(String nome) {
        int ponto = nome.lastIndexOf('.');
        if (ponto == -1 || ponto == nome.length() - 1) {
            return "sem-extensao";
        }
        return nome.substring(ponto + 1).toLowerCase();
    }

    public Path getCaminho() {
        return caminho;
    }

    public String getNome() {
        return nome;
    }

    public String getExtensao() {
        return extensao;
    }

    @Override
    public String toString() {
        return "Arquivo{nome='" + nome + "', extensao='" + extensao + "'}";
    }
}