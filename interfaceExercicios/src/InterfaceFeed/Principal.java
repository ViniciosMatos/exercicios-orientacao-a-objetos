package InterfaceFeed;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Midia> feed = new ArrayList<>();

        boolean postando = true;
        while (postando){
            System.out.println("Qual o titulo: ");
            String titulo = input.nextLine();

            System.out.println("Qual o autor: ");
            String autor = input.nextLine();

            System.out.println("Qual a url: ");
            String url = input.nextLine();

            System.out.println("Qual o formato da mídia? 1- Video 2- Podcast 3- ArtigoNarrado");
            int tipoMidia = input.nextInt();
            input.nextLine();

            switch (tipoMidia) {
                case 1:
                    feed.add(new Video(titulo, autor, url));
                    break;
                case 2:
                    feed.add(new Podcast(titulo, autor, url));
                    break;
                case 3:
                    feed.add(new ArtigoNarrado(titulo, autor, url));
                    break;
            }



            System.out.println("Deseja registrar outra mídia? 1- sim 2- nao");
            int opcao = input.nextInt();
            input.nextLine();
            if (opcao == 2){
                postando = false;
            }
        }

    }
}
