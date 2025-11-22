import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        RentalService rentalService = new RentalService();
        Scanner sc = new Scanner(System.in);

        // Sample Cars
        rentalService.addCar(new Car(1, "Toyota", "Innova", 2500));
        rentalService.addCar(new Car(2, "Hyundai", "i20", 1500));
        rentalService.addCar(new Car(3, "Mahindra", "Thar", 3500));

        while (true) {
            System.out.println("\n===== CAR RENTAL SYSTEM =====");
            System.out.println("1. View All Cars");
            System.out.println("2. View Available Cars");
            System.out.println("3. Rent a Car");
            System.out.println("4. Return a Car");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    rentalService.showAllCars();
                    break;

                case 2:
                    rentalService.showAvailableCars();
                    break;

                case 3:
                    System.out.print("Enter Car ID to rent: ");
                    int carId = sc.nextInt();
                    System.out.print("Enter number of days: ");
                    int days = sc.nextInt();
                    double amount = rentalService.rentCar(carId, days);

                    if (amount != -1) {
                        System.out.println("Car rented successfully! Total amount: ₹" + amount);
                    } else {
                        System.out.println("Car not available!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Car ID to return: ");
                    int returnId = sc.nextInt();
                    rentalService.returnCar(returnId);
                    System.out.println("Car returned successfully!");
                    break;

                case 5:
                    System.out.println("Thank you for using Car Rental System!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
