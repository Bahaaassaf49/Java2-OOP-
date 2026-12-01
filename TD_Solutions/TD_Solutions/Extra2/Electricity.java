/**
 * Extra 2 - class Electricity (implemented from the UML diagram).
 */
public class Electricity {

    private String name;
    private int serial;
    private int previous;        // default is 0
    private int current;         // default is 0
    private boolean isPaid;      // default is false

    /** Default constructor. */
    public Electricity() {
        this.name = "";
        this.serial = 0;
        this.previous = 0;
        this.current = 0;
        this.isPaid = false;
    }

    /** Constructor with the customer name and the serial number. */
    public Electricity(String CustomerName, int serialNb) {
        this.name = CustomerName;
        this.serial = serialNb;
        this.previous = 0;
        this.current = 0;
        this.isPaid = false;
    }

    /**
     * The current value is updated by "value".
     * The previous takes the old current value if the facture is paid;
     * otherwise it preserves its value.
     * (When the facture was paid, the new reading starts a new, unpaid facture.)
     */
    public void updateConsumption(int value) {
        if (isPaid) {
            previous = current;
            isPaid = false;
        }
        current = value;
    }

    /**
     * Prints the information of the object:
     *  - not paid : Customer Sami of serial 123 must pay 1100$
     *  - paid     : Customer Sami of serial 123 has paid 1100$
     */
    public void printInfo() {
        if (isPaid) {
            System.out.println("Customer " + name + " of serial " + serial
                    + " has paid " + calculateFacture() + "$");
        } else {
            System.out.println("Customer " + name + " of serial " + serial
                    + " must pay " + calculateFacture() + "$");
        }
    }

    /**
     * Facture = branch1*1$ + branch2*2$ + branch3*4$
     *  - branch1 : the first 100 kwh consumed
     *  - branch2 : the second 200 kwh consumed
     *  - branch3 : the consumed kwh above 300
     */
    public int calculateFacture() {
        int consumed = getConsumption();

        int branch1 = Math.min(consumed, 100);
        int branch2 = Math.min(Math.max(consumed - 100, 0), 200);
        int branch3 = Math.max(consumed - 300, 0);

        return branch1 * 1 + branch2 * 2 + branch3 * 4;
    }

    /** Returns the consumed kwh = current - previous. */
    public int getConsumption() {
        return current - previous;
    }

    /** Changes isPaid into true to indicate that the facture is paid by the customer. */
    public void payFacture() {
        isPaid = true;
    }
}
