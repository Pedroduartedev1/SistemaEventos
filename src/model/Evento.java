package model;

import java.time.LocalDateTime;

public class Evento {

    private int id;
    private String nome;
    private String endereco;
    private Categoria categoria;
    private LocalDateTime dataHora;
    private String descricao;

    public Evento(int id, String nome, String endereco,
                  Categoria categoria, LocalDateTime dataHora,
                  String descricao) {

        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.dataHora = dataHora;
        this.descricao = descricao;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public LocalDateTime getDataHora() { return dataHora; }

    public String toFileString() {
        return id + ";" + nome + ";" + endereco + ";" +
               categoria + ";" + dataHora + ";" + descricao;
    }

    public static Evento fromFileString(String linha) {
        String[] p = linha.split(";");
        return new Evento(
            Integer.parseInt(p[0]),
            p[1],
            p[2],
            Categoria.valueOf(p[3]),
            LocalDateTime.parse(p[4]),
            p[5]
        );
    }

    @Override
    public String toString() {
        return "\nID: " + id +
               "\nNome: " + nome +
               "\nEndereço: " + endereco +
               "\nCategoria: " + categoria +
               "\nData/Hora: " + dataHora +
               "\nDescrição: " + descricao + "\n";
    }
}