package com.organizador.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * Lê as regras de organização de um arquivo .properties.
 * Cada linha mapeia uma extensão para uma pasta de destino.
 * Exemplo: pdf=Documentos
 */
public class ConfiguracaoLeitor {

    public static Map<String, String> carregar(String caminhoArquivo) {
        Map<String, String> regras = new HashMap<>();
        Properties props = new Properties();

        try (FileInputStream fis = new FileInputStream(caminhoArquivo)) {
            props.load(fis);
            for (String chave : props.stringPropertyNames()) {
                regras.put(chave.toLowerCase().trim(), props.getProperty(chave).trim());
            }
            System.out.println("⚙ Regras carregadas: " + regras.size() + " extensões configuradas.");
        } catch (IOException e) {
            System.out.println("⚠ Arquivo de configuração não encontrado. Usando regras padrão.");
            regras = regrasPadrao();
        }

        return regras;
    }

    private static Map<String, String> regrasPadrao() {
        Map<String, String> regras = new HashMap<>();

        // Imagens
        regras.put("jpg",  "Imagens");
        regras.put("jpeg", "Imagens");
        regras.put("png",  "Imagens");
        regras.put("gif",  "Imagens");
        regras.put("svg",  "Imagens");
        regras.put("webp", "Imagens");

        // Documentos
        regras.put("pdf",  "Documentos");
        regras.put("doc",  "Documentos");
        regras.put("docx", "Documentos");
        regras.put("txt",  "Documentos");
        regras.put("xlsx", "Documentos");
        regras.put("pptx", "Documentos");

        // Vídeos
        regras.put("mp4",  "Videos");
        regras.put("mov",  "Videos");
        regras.put("avi",  "Videos");
        regras.put("mkv",  "Videos");

        // Áudio
        regras.put("mp3",  "Audio");
        regras.put("wav",  "Audio");
        regras.put("flac", "Audio");

        // Código
        regras.put("java", "Codigo");
        regras.put("py",   "Codigo");
        regras.put("js",   "Codigo");
        regras.put("html", "Codigo");
        regras.put("css",  "Codigo");

        // Compactados
        regras.put("zip",  "Compactados");
        regras.put("rar",  "Compactados");
        regras.put("7z",   "Compactados");

        return regras;
    }
}