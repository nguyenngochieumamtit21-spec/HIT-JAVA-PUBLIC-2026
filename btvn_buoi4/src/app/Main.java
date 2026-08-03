package app;

import model.ElectronicToy;
import model.PlushToy;
import model.Toy;

public class Main {
    public static void main(String[] args) {
        Toy[] toys = new Toy[3];

        toys[0] = new Toy("T01", "Bộ xếp hình Lego", 300.0, 15);

        toys[1] = new ElectronicToy("E01", "Robot thông minh", 800.0, 5, 12);

        toys[2] = new PlushToy("P01", "Gấu bông Teddy", 150.0, 20, "Bông gòn");

        System.out.println("=== DANH SÁCH ĐỒ CHƠI ===\n");
        for (Toy toy : toys) {
            toy.printInfo();
            System.out.println("-------------------------");
        }
    }
}