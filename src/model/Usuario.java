package model;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private int id;
    private String nome;
    private String email;
    private String cidade;
    private List<Integer> eventosConfirmados = new ArrayList<>();

    public Usuario(int id, String nome, String email, String cidade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cidade = cidade;
    }

    public void confirmarEvento(int eventoId) {
        eventosConfirmados.add(eventoId);
    }

    public void cancelarEvento(int eventoId) {
        eventosConfirmados.remove(Integer.valueOf(eventoId));
    }

    public List<Integer> getEventosConfirmados() {
        return eventosConfirmados;
    }

    public String getCidade() {
        return cidade;
    }
}