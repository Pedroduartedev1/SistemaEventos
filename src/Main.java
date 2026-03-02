import model.*;
import service.SistemaEventos;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SistemaEventos sistema = new SistemaEventos();

        while (true) {

            System.out.println("\n1 - Cadastrar Evento");
            System.out.println("2 - Listar Eventos");
            System.out.println("0 - Sair");

            int op = sc.nextInt();
            sc.nextLine();

            if (op == 1) {

                System.out.print("Nome: ");
                String nome = sc.nextLine();

                System.out.print("Endereço: ");
                String endereco = sc.nextLine();

                System.out.print("Categoria (FESTA, SHOW, ESPORTIVO, CULTURAL, OUTROS): ");
                Categoria cat = Categoria.valueOf(sc.nextLine().toUpperCase());

                System.out.print("Ano: ");
                int ano = sc.nextInt();
                System.out.print("Mes: ");
                int mes = sc.nextInt();
                System.out.print("Dia: ");
                int dia = sc.nextInt();
                System.out.print("Hora: ");
                int hora = sc.nextInt();
                System.out.print("Minuto: ");
                int minuto = sc.nextInt();
                sc.nextLine();

                System.out.print("Descrição: ");
                String desc = sc.nextLine();

                Evento e = new Evento(
                        (int)(Math.random()*10000),
                        nome,
                        endereco,
                        cat,
                        LocalDateTime.of(ano, mes, dia, hora, minuto),
                        desc
                );

                sistema.cadastrarEvento(e);

            } else if (op == 2) {
                for (Evento e : sistema.listarEventosOrdenados()) {

                    if (e.getDataHora().isBefore(LocalDateTime.now())) {
                        System.out.println("[JÁ OCORREU]");
                    } else if (e.getDataHora().isEqual(LocalDateTime.now())) {
                        System.out.println("[ACONTECENDO AGORA]");
                    }

                    System.out.println(e);
                }
            } else {
                break;
            }
        }
    }
}