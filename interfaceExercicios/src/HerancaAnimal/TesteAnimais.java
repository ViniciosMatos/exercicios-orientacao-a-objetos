package HerancaAnimal;

import java.util.ArrayList;
import java.util.Scanner;

public class TesteAnimais {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Animal> zoologico = new ArrayList<>();
        Peixe peixe = new Peixe("pexie", 10, 0, "Cinzenta", "Mar", 2, "Barbatana");

        zoologico.add(peixe);


    }
}
