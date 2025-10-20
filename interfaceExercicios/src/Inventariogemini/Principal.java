package Inventariogemini;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        ArrayList<Ativo> inventario = new ArrayList<>();

        Equipamento equipamento = new Equipamento("Nome nao sei", 100.0, 2010);
        Software software = new Software("Photoshop", 100, "2017");

        inventario.add(equipamento);
        inventario.add(software);

        for (Ativo item : inventario) {
            item.exibirInformacoes();
            item.imprimirDetalhes();
            System.out.println(item.calcularDepreciacaoAnual());

        }

    }
}
