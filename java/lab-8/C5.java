import java.util.Scanner;

class House {
    String address;
    int numberOfRooms;
    double area;

    private static double pricePerSquareMeter;
    public House(String address, int numberOfRooms, double area) {
        this.address = address;
        this.numberOfRooms = numberOfRooms;
        this.area = area;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public int getNumberOfRooms() {
        return numberOfRooms;
    }
    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }
    public double getArea() {
        return area;
    }
    public void setArea(double area) {
        this.area = area;
    }
    public static void setPricePerSquareMeter(double price) {
        pricePerSquareMeter = price;
    }
    public static double getPricePerSquareMeter() {
        return pricePerSquareMeter;
    }
    public double calculatePrice() {
        return area * pricePerSquareMeter;
    }
    public void displayDetails() {
        System.out.println("Address: " + address);
        System.out.println("Number of Rooms: " + numberOfRooms);
        System.out.println("Area: " + area + " sq.m");
        System.out.println("Price per sq.m: " + pricePerSquareMeter);
        System.out.println("Calculated Price: " + calculatePrice());
        System.out.println("");
    }
}

public class C5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Price per Square Meter: ");
        double price = sc.nextDouble();
        House.setPricePerSquareMeter(price);

        House[] houses = new House[3];

        sc.nextLine();
        for (int i = 0; i < houses.length; i++) {
            System.out.println("\nEnter details for House " + (i + 1));
            System.out.print("Enter Address: ");
            String addr = sc.nextLine();
            System.out.print("Enter Number of Rooms: ");
            int rooms = sc.nextInt();
            System.out.print("Enter Area (sq.m): ");
            double area = sc.nextDouble();
            sc.nextLine();
            houses[i] = new House(addr, rooms, area);
        }

        System.out.println("\nHouse Details");
        for (House h : houses) {
            h.displayDetails();
        }

        sc.close();
    }
}