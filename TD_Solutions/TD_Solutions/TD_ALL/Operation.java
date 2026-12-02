package TD_ALL;

public class Operation {
    public String operName;
    public double Oprfees;
    public Operation(String operName, double Oprfees) throws IllegalFeesException{
        this.operName=operName;
        if(Oprfees<0 || Oprfees>5000)
            throw new IllegalFeesException(Oprfees + " is not valid fees !! the range is [0,5000") ;
     else
        this.Oprfees=Oprfees ;     
    }
}
