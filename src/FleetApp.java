import java.util.*;

public class FleetApp {
    private List<Vehicle> vehicles = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        int choice;
        do {
            System.out.println("\nFleet Management System");
            System.out.println("1. Print all vehicles");
            System.out.println("2. Add new car");
            System.out.println("3. Add new bus");
            System.out.println("4. Show total yearly insurance fees");
            System.out.println("5. Show vehicles older than N years");
            System.out.println("6. Perform service for all vehicles");
            System.out.println("7. Quit");
            System.out.print("Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    printAllVehicles();
                    break;
                case 2:
                    addCar();
                    break;
                case 3:
                    addBus();
                    break;
                case 4:
                    showTotalInsurance();
                    break;
                case 5:
                    showOldVehicles();
                    break;
                case 6:
                    performAllServices();
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 7);
    }

    private void printAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet.");
        } else {
            for (Vehicle v : vehicles) {
                System.out.println(v);
            }
        }
    }

    private void addCar() {
        try {
            System.out.print("Model: ");
            String model = scanner.nextLine();
            System.out.print("Year: ");
            int year = scanner.nextInt();
            System.out.print("Base Price: ");
            double price = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Number of Doors: ");
            int doors = scanner.nextInt();
            vehicles.add(new Car(model, year, price, doors));
            System.out.println("Car added.");
        } catch (Exception e) {
            System.out.println("Invalid input: " + e.getMessage());
            scanner.nextLine();
        }
    }

    private void addBus() {
        try {
            System.out.print("Model: ");
            String model = scanner.nextLine();
            System.out.print("Year: ");
            int year = scanner.nextInt();
            System.out.print("Base Price: ");
            double price = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Passenger Capacity: ");
            int capacity = scanner.nextInt();
            vehicles.add(new Bus(model, year, price, capacity));
            System.out.println("Bus added.");
        } catch (Exception e) {
            System.out.println("Invalid input: " + e.getMessage());
            scanner.nextLine();
        }
    }

    private void showTotalInsurance() {
        double total = 0;
        for (Vehicle v : vehicles) {
            total += v.calculateInsuranceFee();
        }
        System.out.println("Total yearly insurance fees: $" + total);
    }

    private void showOldVehicles() {
        System.out.print("Current year: ");
        int currentYear = scanner.nextInt();
        System.out.print("N years: ");
        int n = scanner.nextInt();
        boolean found = false;
        for (Vehicle v : vehicles) {
            if (v.getAge(currentYear) > n) {
                System.out.println(v);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicles older than " + n + " years.");
        }
    }

    private void performAllServices() {
        Servicable s = new Car("Test", 2020, 10000, 4);
        s.performService();
        for (Vehicle v : vehicles) {
            v.performService();
        }
    }

    public static void main(String[] args) {
        new FleetApp().run();
    }
}