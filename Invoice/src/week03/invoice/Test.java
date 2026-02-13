package week03.invoice;

public class Test {

    public static void main(String[] args) {

        Invoice inv = new Invoice("Qwerty", "PC", 3, 25.5);

        System.out.println("Part number: " +inv.getPartNumber());
        System.out.println("Description: " +inv.getPartDescription());
        System.out.println("Quantity: " +inv.getQuantity());
        System.out.println("Price per item: " +inv.getPricePerItem());
        System.out.println("Total price: " +inv.getPricePerItem()*inv.getQuantity());
    }
}
