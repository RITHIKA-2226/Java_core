import java.util.Scanner;
class Vehicle {
    double dailyRate;
    Vehicle(double dailyRate){
        this.dailyRate = dailyRate;
    }
    double calculateRentalCharge(int rentalDays){
        return dailyRate * rentalDays;
    }
    String getVehicleType(){
        return "Vehicle";
    }
}
class Car extends Vehicle{
    Car(double dailyRate){
        super(dailyRate);
    }
    @Override 
    String getVehicleType(){
        return "Car";
    }
}
class Bike extends Vehicle{
    Bike(double dailyRate){
        super(dailyRate);
    }
    @Override 
    String getVehicleType(){
        return "Bike";
    }
}
class Truck extends Vehicle{
    Truck(double dailyRate){
        super(dailyRate);
    }
    @Override 
    String getVehicleType(){
        return "Truck";
    }
}

class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int vehicleType = sc.nextInt();
        int rentalDays = sc.nextInt();

        Vehicle vehicle = null;

        if (vehicleType == 1) {
            vehicle = new Car(1500.0);
        }
        else if (vehicleType == 2) {
            vehicle = new Bike(600.0);
        }
        else if (vehicleType == 3) {
            vehicle = new Truck(3000.0);
        }

        double rentalCharge = vehicle.calculateRentalCharge(rentalDays);

        System.out.println("Vehicle Type: " + vehicle.getVehicleType());
        System.out.printf("Rental Charge: %.2f", rentalCharge);

        sc.close();
    }
}
