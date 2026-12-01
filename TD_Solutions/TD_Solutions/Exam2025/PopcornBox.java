package Exam2025;
import java.time.LocalDate;
public class PopcornBox extends GeneralPopcornBox {
    public LocalDate expDate;
    boolean hasCaramel;
    public popcorBox(char size, double price, LocalDate expDate, boolean hasCaramel) throws NegativePriceExceptions.InvalidSizeException {
        super(size, price);
        this.expDate = expDate;
        this.hasCaramel = hasCaramel;
    }
    @Override 
    public double getFinalPrice() {
        if(hasCaramel){
            return 1.1*price;
        }else{
            return price;
        }
        @Override 

        public int compareTo (PopcornBox p){
            return expDate.compareTo(p.expDate);
        }
}
}