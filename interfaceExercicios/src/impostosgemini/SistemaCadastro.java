package impostosgemini;

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaCadastro {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Tributavel> array = new ArrayList<>();

        boolean cadastrando = true;
        while (cadastrando) {
            System.out.println("Escolha um tipo de bem para cadastrar: 1- imóvel 2- veículo");
            int tipoDoBem = input.nextInt();
            input.nextLine();

            switch (tipoDoBem) {
                case 1:
                    System.out.println("Insira o nome do imóvel: ");
                    String nomeI = input.nextLine();

                    System.out.println("Digite o valor: ");
                    double valorI = input.nextDouble();
                    input.nextLine();

                    System.out.println("Endereço: ");
                    String endereco = input.nextLine();

                    array.add(new Imovel(nomeI, valorI, endereco));
                    break;

                case 2:
                    System.out.println("Insira o nome do veiculo: ");
                    String nomeV = input.nextLine();

                    System.out.println("Digite o valor: ");
                    double valorV = input.nextDouble();
                    input.nextLine();

                    System.out.println("Endereço: ");
                    String anoFabricacao = input.nextLine();

                    array.add(new Imovel(nomeV, valorV, anoFabricacao));
                    break;
            }
            System.out.println("Deseja cadastrar outro bem? 1- sim 2- nao");
            int opcao = input.nextInt();

        }
    }
}
