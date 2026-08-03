package model;

public class ElectronicToy extends Toy {
    private int warranty; // Thời gian bảo hành (tháng)

    public ElectronicToy() {
        super();
    }

    public ElectronicToy(String id, String name, double price, int quantity, int warranty) {
        super(id, name, price, quantity);
        this.warranty = warranty;
    }

    public int getWarranty() {
        return warranty;
    }

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }

    @Override
    public double calculateDiscount() {
        if (getPrice() > 500.0) {
            return getPrice() * 0.05;
        }
        return 0;
    }

    @Override
    public void printInfo() {
        super.printInfo(); // In thông tin cơ bản từ lớp Toy
        System.out.println("Bảo hành: " + warranty + " tháng");
        System.out.println("Giảm giá: " + calculateDiscount());
    }
}