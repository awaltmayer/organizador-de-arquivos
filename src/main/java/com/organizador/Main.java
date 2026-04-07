package com.organizador;

import com.organizador.service.Organizador;
import com.organizador.config.ConfiguracaoLeitor;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Organizador de Arquivos ===\n");

        // Define a pasta que será organizada
        // Troque pelo caminho da sua pasta de Downloads, por exemplo:
        // Path pastaAlvo = Paths.get(System.getProperty("user.home"), "Downloads");
        Path pastaAlvo = Paths.get("pasta-teste");

        // Carrega as regras do arquivo de configuração
        Map<String, String> regras = ConfiguracaoLeitor.carregar("config/regras.properties");

        // Cria o organizador e executa
        Organizador organizador = new Organizador(pastaAlvo, regras);
        organizador.organizar();

        System.out.println("\n✅ Organização concluída!");
    }
}