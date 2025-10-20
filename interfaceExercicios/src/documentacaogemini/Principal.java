package documentacaogemini;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        ArrayList<Processavel> array = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        boolean enviando = true;

        while (enviando) {
            System.out.println("Texto: ");
            String texto = sc.nextLine();

            System.out.println("Tipo do docs 1- pdf 2- texto");
            int tipo = sc.nextInt();
            sc.nextLine();

            switch (tipo){
                case 1:
                    DocumentoPdf pdf = new DocumentoPdf();
                    pdf.carregarConteudo(texto);
                    array.add(pdf);
                    break;
                case 2:
                    DocumentoText txt = new DocumentoText();
                    txt.carregarConteudo(texto); // Garanta que 'texto' está sendo passado aqui
                    array.add(txt);
                    break;
            }

            System.out.println("Enviar outro docs? 1-sim 2-nao");
            int dnv = sc.nextInt();
            sc.nextLine();
            if (dnv == 2) {
                enviando = false;
            }
        }

        for (Processavel conteudo : array) {
            conteudo.imprimir();
        }



    }

}
