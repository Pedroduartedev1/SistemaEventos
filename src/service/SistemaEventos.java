package service;

import model.Evento;
import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class SistemaEventos {

    private List<Evento> eventos = new ArrayList<>();
    private final String ARQUIVO = "events.data";

    public SistemaEventos() {
        carregarEventos();
    }

    public void cadastrarEvento(Evento evento) {
        eventos.add(evento);
        salvarEventos();
    }

    public List<Evento> listarEventosOrdenados() {
        eventos.sort(Comparator.comparing(Evento::getDataHora));
        return eventos;
    }

    private void salvarEventos() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (Evento e : eventos) {
                writer.write(e.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar.");
        }
    }

    private void carregarEventos() {
        File file = new File(ARQUIVO);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                eventos.add(Evento.fromFileString(linha));
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar.");
        }
    }
}