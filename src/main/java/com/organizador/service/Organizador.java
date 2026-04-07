package com.organizador.service;

import com.organizador.model.Arquivo;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Orquestra o processo completo: lista, classifica e move os arquivos.
 */
public class Organizador {

    private final Path pastaRaiz;
    private final Classificador classificador;

    public Organizador(Path pastaRaiz, Map<String, String> regras) {
        this.pastaRaiz = pastaRaiz;
        this.classificador = new Classificador(regras);
    }

    public void organizar() {
        List<Arquivo> arquivos = listarArquivos();

        if (arquivos.isEmpty()) {
            System.out.println("Nenhum arquivo encontrado em: " + pastaRaiz);
            return;
        }

        System.out.println("📂 Pasta: " + pastaRaiz.toAbsolutePath());
        System.out.println("📄 Arquivos encontrados: " + arquivos.size() + "\n");

        for (Arquivo arquivo : arquivos) {
            mover(arquivo);
        }
    }

    private List<Arquivo> listarArquivos() {
        try (var stream = Files.list(pastaRaiz)) {
            return stream
                .filter(Files::isRegularFile)  // ignora subpastas
                .map(Arquivo::new)
                .collect(Collectors.toList());
        } catch (IOException e) {
            System.err.println("Erro ao listar arquivos: " + e.getMessage());
            return List.of();
        }
    }

    private void mover(Arquivo arquivo) {
        String pastaDestino = classificador.classificar(arquivo);
        Path destino = pastaRaiz.resolve(pastaDestino);

        try {
            // Cria a subpasta de destino se não existir
            Files.createDirectories(destino);

            Path caminhoFinal = destino.resolve(arquivo.getNome());

            // Evita sobrescrever arquivos com o mesmo nome
            if (Files.exists(caminhoFinal)) {
                caminhoFinal = resolverConflito(destino, arquivo.getNome());
            }

            Files.move(arquivo.getCaminho(), caminhoFinal, StandardCopyOption.ATOMIC_MOVE);
            System.out.println("✔ " + arquivo.getNome() + " → " + pastaDestino + "/");

        } catch (IOException e) {
            System.err.println("✘ Erro ao mover " + arquivo.getNome() + ": " + e.getMessage());
        }
    }

    /**
     * Se já existe um arquivo com o mesmo nome, adiciona um número no final.
     * Ex: foto.jpg → foto_2.jpg
     */
    private Path resolverConflito(Path pasta, String nomeOriginal) {
        String nome = nomeOriginal;
        int ponto = nomeOriginal.lastIndexOf('.');
        String base = (ponto != -1) ? nomeOriginal.substring(0, ponto) : nomeOriginal;
        String ext  = (ponto != -1) ? nomeOriginal.substring(ponto) : "";

        int contador = 2;
        Path candidato;
        do {
            nome = base + "_" + contador + ext;
            candidato = pasta.resolve(nome);
            contador++;
        } while (Files.exists(candidato));

        return candidato;
    }
}