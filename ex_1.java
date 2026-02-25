package assignments.assi_2;

import java.util.Scanner;

class Odometer {

    private double miles;
    private double fuel_efficiency;

    public void set_miles(double miles) {
        this.miles = miles;
    }

    // measured by miles per gallon
    public void set_fuel_efficiency(double fuel_efficiency) {
        this.fuel_efficiency = fuel_efficiency;
    }

    public int get_gallons_num() {

        return (int) (miles / fuel_efficiency);
    }

    public double add_miles(double miles) {

        this.miles += miles;

        return this.miles;
    }

    // mutator to reset the odometer to zero miles
    public void reset() {
        miles = 0;
    }
}

public class ex_1 {

    public void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Odometer trip = new Odometer();

        System.out.print("miles: ");
        trip.add_miles(input.nextDouble());

        System.out.print("fuel efficiency: ");
        trip.set_fuel_efficiency(input.nextDouble());

        System.out.print("add more miles :");
        trip.add_miles(input.nextDouble());
        System.out.printf("number of consumed gallons : %d\n", trip.get_gallons_num());

        System.out.println("after reset:");
        trip.reset();
        System.out.printf("number of consumed gallons : %d", trip.get_gallons_num());

    }

}



// output:
// miles: 100
// fuel efficiency: 25
// add more miles :50
// number of consumed gallons : 6
// after reset:
// number of consumed gallons : 0