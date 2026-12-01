import java.util.Scanner;

/**
 * Extra 2 - Driver class to test the class Electricity.
 */
public class TestElectricity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // a. Array of two Electricity objects: name and serial given by the user
        Electricity[] customers = new Electricity[2];
        for (int i = 0; i < customers.length; i++) {
            System.out.println("--- Customer " + (i + 1) + " ---");
            System.out.print("Name  : ");
            String name = sc.nextLine().trim();
            System.out.print("Serial: ");
            int serial = Integer.parseInt(sc.nextLine().trim());
            customers[i] = new Electricity(name, serial);
        }

        // b. Update the consumption of the first customer to 250 kwh
        customers[0].updateConsumption(250);

        // c. Pay the facture of the 1st customer: display before and after payment
        System.out.println("\n[c] First customer, before payment:");
        customers[0].printInfo();
        customers[0].payFacture();
        System.out.println("[c] First customer, after payment:");
        customers[0].printInfo();

        // d. Update the consumption of the 2nd customer to 400 kwh
        customers[1].updateConsumption(400);
        System.out.println("\n[d] Second customer after updating to 400 kwh:");
        customers[1].printInfo();

        // e. Update again the consumption of the 2nd customer to 1100 kwh,
        //    while its facture is not yet paid (previous keeps its value)
        customers[1].updateConsumption(1100);
        System.out.println("\n[e] Second customer after updating to 1100 kwh (facture not paid yet):");
        customers[1].printInfo();

        // f. Pay the facture of the 2nd customer: display before and after payment
        System.out.println("\n[f] Second customer, before payment:");
        customers[1].printInfo();
        customers[1].payFacture();
        System.out.println("[f] Second customer, after payment:");
        customers[1].printInfo();
        
    }
}
