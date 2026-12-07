import java.util.Scanner;

public class Fuelcost {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the distance (km):");
        double distance=sc.nextDouble();
        System.out.println("enter milage (km per litre)");
        double milege=sc.nextDouble();
        System.out.println("enter fuel price per litre :");
        double fuelprice=sc.nextDouble();

        double fuelNeeded=distance/milege;
        double totalcost=fuelNeeded*fuelprice;
        System.out.println("fule need :"+fuelNeeded);
        System.out.println("total cost of the fuel :"+totalcost);

    }
    
}
